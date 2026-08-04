package com.example.mslibrarymanagementsystem.controller;

import com.example.mslibrarymanagementsystem.criteria.PageCriteria;
import com.example.mslibrarymanagementsystem.dto.MemberRequestDto;
import com.example.mslibrarymanagementsystem.dto.MemberResponseDto;
import com.example.mslibrarymanagementsystem.response.PageResponse;
import com.example.mslibrarymanagementsystem.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Member Controller", description = "Member Management APIs")
@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @Operation(summary = "create member")
    @PostMapping
    @ResponseStatus(CREATED)
    public void createNewMember(@Valid @RequestBody MemberRequestDto dto){
        memberService.createNewMember(dto);
    }

    @Operation(summary = "get member by id")
    @GetMapping("/{id}")
    public MemberResponseDto getMemberById(@PathVariable Long id){
        return memberService.getMemberById(id);
    }

    @Operation(summary = "get all members")
    @GetMapping
    public PageResponse<MemberResponseDto> getAllMembers(PageCriteria criteria) {
        return memberService.getAllMembers(criteria);
    }

    @Operation(summary = "delete member")
    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteMemberById(@PathVariable Long id){
        memberService.deleteMemberById(id);
    }

    @Operation(summary = "update member")
    @PutMapping("/{id}")
    public void updateMemberById(@PathVariable Long id, @Valid @RequestBody MemberRequestDto dto){
        memberService.updateMemberById(id, dto);
    }
}
