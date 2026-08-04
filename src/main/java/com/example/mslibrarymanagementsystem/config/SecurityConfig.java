package com.example.mslibrarymanagementsystem.config;

import com.example.mslibrarymanagementsystem.security.CustomAccessDeniedHandler;
import com.example.mslibrarymanagementsystem.security.CustomAuthenticationEntryPoint;
import com.example.mslibrarymanagementsystem.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final CustomAuthenticationEntryPoint customAuthenticationEntryPoint;
    private final CustomAccessDeniedHandler customAccessDeniedHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable);
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers(
                        "/auth/register",
                        "/auth/login",
                        "/swagger-ui/**",
                        "/swagger-ui.html",
                        "/v3/api-docs/**"
                ).permitAll()
                .requestMatchers(HttpMethod.POST,
                        "/members/**",
                        "/books/**",
                        "/authors/**",
                        "/categories/**")
                .hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT,
                        "/members/**",
                        "/books/**",
                        "/authors/**",
                        "/categories/**")
                .hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE,
                        "/members/**",
                        "/books/**",
                        "/authors/**",
                        "/categories/**")
                .hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET,
                        "/members/**",
                        "/books/**",
                        "/authors/**",
                        "/categories/**")
                .hasAnyRole("USER", "ADMIN")
                .anyRequest().authenticated()
        );
        http.sessionManagement(session ->
                session.sessionCreationPolicy(STATELESS));
        http.exceptionHandling(exception -> exception
                .authenticationEntryPoint(customAuthenticationEntryPoint)
                .accessDeniedHandler(customAccessDeniedHandler)
        );
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
