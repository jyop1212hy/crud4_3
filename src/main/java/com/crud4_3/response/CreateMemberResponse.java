package com.crud4_3.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class CreateMemberResponse {

    private final Long id;
    private final String name;
    private final String email;
}
