package com.crud4_3.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class ApiResponse<T> {

    private final String massage;
    private final int status;
    private final T data;

}
