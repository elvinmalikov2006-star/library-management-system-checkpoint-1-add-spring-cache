package com.example.mslibrarymanagementsystem.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PageResponse<T> {
    private List<T> data;
    private Integer page;
    private Integer count;
    private Integer totalPages;
    private Long totalElements;
}
