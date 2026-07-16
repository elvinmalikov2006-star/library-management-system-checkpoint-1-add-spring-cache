package com.example.mslibrarymanagementsystem.service;

import com.example.mslibrarymanagementsystem.dao.entity.MemberEntity;
import com.example.mslibrarymanagementsystem.dao.repository.MemberRepository;
import com.example.mslibrarymanagementsystem.dto.MemberRequestDto;
import com.example.mslibrarymanagementsystem.dto.MemberResponseDto;
import com.example.mslibrarymanagementsystem.exception.MemberNotFoundException;
import com.example.mslibrarymanagementsystem.mapper.MemberMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.mslibrarymanagementsystem.mapper.MemberMapper.mapToMemberEntity;
import static com.example.mslibrarymanagementsystem.mapper.MemberMapper.mapToMemberResponseDto;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private static final String MEMBER_NOT_FOUND = "Member not found";

    public void createNewMember(MemberRequestDto dto){
        memberRepository.save(mapToMemberEntity(dto));
    }

    public MemberResponseDto getMemberById(Long id){
        var member = memberRepository.findById(id);
        if (member.isEmpty()){
            throw new MemberNotFoundException(MEMBER_NOT_FOUND);
        }
        return mapToMemberResponseDto(member.get());
    }

    public List<MemberResponseDto> getAllMembers(){
        List<MemberEntity> list = memberRepository.findAll();
        if (list.isEmpty()){
            throw new MemberNotFoundException(MEMBER_NOT_FOUND);
        }
        return list.stream()
                .map(MemberMapper::mapToMemberResponseDto)
                .toList();
    }

    public void deleteMemberById(Long id){
        memberRepository.deleteById(id);
    }

    public void updateMemberById(Long id, MemberRequestDto dto){
        var member = memberRepository.findById(id);
        if (member.isEmpty()){
            throw new MemberNotFoundException(MEMBER_NOT_FOUND);
        }
        var newMember = member.get();
        newMember.setName(dto.getName());
        newMember.setSurname(dto.getSurname());
        newMember.setEmail(dto.getEmail());
        newMember.setPhoneNumber(dto.getPhoneNumber());
        memberRepository.save(newMember);
    }
}
