package com.crud4_3.dto;

public class MemberDTO {

    private Long id;
    private String name;
    private String email;

    public MemberDTO(Long id, String name, String email ) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
