package com.crud4_3.request;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UpdateMemberRequest {

    private String name;
    private String email;
    private String password;
}
