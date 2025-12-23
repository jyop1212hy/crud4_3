package com.crud4_3.service;

import com.crud4_3.dto.MemberDTO;
import com.crud4_3.entity.Member;
import com.crud4_3.repositroy.MemberRepository;
import com.crud4_3.request.CreateMemberRequest;
import com.crud4_3.request.UpdateMemberRequest;
import com.crud4_3.response.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    //생성
    @Transactional
    public CreateMemberResponse create(CreateMemberRequest request) {

        Member member = new Member(request.getName(), request.getEmail(), request.getPassword());

        Member saveMember = memberRepository.save(member);

        return new CreateMemberResponse(saveMember.getId(), saveMember.getName(), saveMember.getEmail());
    }

    //단건 조회
    @Transactional
    public FindMemberResponse findMember(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("아이디를 찾을수 없습니다."));

        return new FindMemberResponse(member.getId(), member.getName(), member.getEmail());
    }


    //다건 조회
    @Transactional
    public FindMemberPageResponse findMemberPage(int page, int size) {

        Pageable pageRequest = PageRequest.of(page, size);

        Page<Member> memberPage = memberRepository.findAll(pageRequest);

        List<Member> content = memberPage.getContent();

        List<MemberDTO> memberlist = new ArrayList<>();
        for (Member member : content) {
            MemberDTO memberDTO = new MemberDTO(
                    member.getId(),
                    member.getName(),
                    member.getEmail()
            );
            memberlist.add(memberDTO);
        }
        Page<MemberDTO> memberDTOs = new PageImpl<>(memberlist, pageRequest, memberPage.getTotalElements());


        return new FindMemberPageResponse(memberDTOs);
    }

    //수정
    @Transactional
    public UpdateMemberPageResponse update(Long memberId, UpdateMemberRequest request) {

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("아이디를 찾을수 없습니다."));


        if (request.getName() == null) {
            throw new IllegalArgumentException("이름이 입력되지 않았습니다.");
        }
        if (member.getName().equals(request.getName())) {
            throw new IllegalArgumentException("새로운 이름을 입력해주세요");
        }
        if (request.getEmail() == null) {
            throw new IllegalArgumentException("이메일이 입력되지 않았습니다.");
        }
        if (member.getEmail().equals(request.getEmail())) {
            throw new IllegalArgumentException("새로운 이메일을 입력해주세요");
        }
        if (request.getPassword() == null) {
            throw new IllegalArgumentException("비밀번호가 입력되지 않았습니다.");
        }
        if (member.getPassword().equals(request.getPassword())) {
            throw new IllegalArgumentException("새로운 비밀번호를 입력해주세요");
        }

        member.update(request.getName(), request.getEmail(), request.getPassword());

        return new UpdateMemberPageResponse(
                member.getId(),
                member.getName(),
                member.getEmail());
    }


    //삭제
    @Transactional
    public DeleteMemberPageResponse delete(Long memberId) {

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("아이디를 찾을수 없습니다."));

        member.softDelete();

        return new DeleteMemberPageResponse(member.getId());
    }


}
