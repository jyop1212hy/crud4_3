package com.crud4_3.response;

import com.crud4_3.dto.MemberDTO;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;

@Getter
@RequiredArgsConstructor
public class FindMemberPageResponse {

    private final Page<MemberDTO> memberDTOs;

}

