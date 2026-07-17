package com.example.mslibrarymanagementsystem.controller;

import com.example.mslibrarymanagementsystem.criteria.PageCriteria;
import com.example.mslibrarymanagementsystem.dto.MemberRequestDto;
import com.example.mslibrarymanagementsystem.dto.MemberResponseDto;
import com.example.mslibrarymanagementsystem.response.PageResponse;
import com.example.mslibrarymanagementsystem.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void createNewMember(@Valid @RequestBody MemberRequestDto dto){
        memberService.createNewMember(dto);
    }

    @GetMapping("/{id}")
    public MemberResponseDto getMemberById(@PathVariable Long id){
        return memberService.getMemberById(id);
    }

    @GetMapping
    public PageResponse<MemberResponseDto> getAllMembers(PageCriteria criteria) {
        return memberService.getAllMembers(criteria);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteMemberById(@PathVariable Long id){
        memberService.deleteMemberById(id);
    }

    @PutMapping("/{id}")
    public void updateMemberById(@PathVariable Long id, @Valid @RequestBody MemberRequestDto dto){
        memberService.updateMemberById(id, dto);
    }
}
