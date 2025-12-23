package com.crud4_3.controller;

import com.crud4_3.request.CreateMemberRequest;
import com.crud4_3.request.UpdateMemberRequest;
import com.crud4_3.response.*;
import com.crud4_3.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/member/api")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    //생성
    @PostMapping
    public ResponseEntity<ApiResponse<CreateMemberResponse>> createMember(@RequestBody CreateMemberRequest request) {
        ApiResponse<CreateMemberResponse> apiResponse = new ApiResponse<>("성공", 200, memberService.create(request));
        return ResponseEntity.ok(apiResponse);

    }
    //단건 조회
    @GetMapping("/{memberId}")
    public ResponseEntity<ApiResponse<FindMemberResponse>> findMember(@PathVariable Long memberId) {
        ApiResponse<FindMemberResponse> apiResponse = new ApiResponse<>("성공", 200, memberService.findMember(memberId));
        return ResponseEntity.ok(apiResponse);

    }

    //다건 조회
    @GetMapping
    public ResponseEntity<ApiResponse<FindMemberPageResponse>> findMemberPage(@RequestParam(defaultValue = "0") int page,
                                                                              @RequestParam(defaultValue = "10") int size
    ) {
        ApiResponse<FindMemberPageResponse> apiResponse = new ApiResponse<>("성공", 200, memberService.findMemberPage(page, size));
        return ResponseEntity.ok(apiResponse);
    }


    //수정
    @PostMapping("/{memberId}")
    public ResponseEntity<ApiResponse<UpdateMemberPageResponse>> updateMember(@PathVariable Long memberId,
                                                                              @RequestBody UpdateMemberRequest request
    ) {
        ApiResponse<UpdateMemberPageResponse> apiResponse = new ApiResponse<>("성공", 200, memberService.update(memberId, request));
        return ResponseEntity.ok(apiResponse);
    }

    //삭제
    @DeleteMapping("/{memberId}")
    public ResponseEntity<ApiResponse<DeleteMemberPageResponse>> deleteMember(@PathVariable Long memberId) {
        ApiResponse<DeleteMemberPageResponse> apiResponse = new ApiResponse<>("성공", 200, memberService.delete(memberId));
        return ResponseEntity.ok(apiResponse);
    }


}
