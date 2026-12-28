package com.example.demo.controller;

import com.example.demo.common.ApiResponse;
import com.example.demo.dto.ResourceRequest;
import com.example.demo.dto.ResourceUpdateRequest;
import com.example.demo.repository.ResourceRepository;
import com.example.demo.service.ResourceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/resources")
@RequiredArgsConstructor
public class AdminResourceController {

    private final ResourceService resourceService;

    // 자원 등록
    @PostMapping
    public ApiResponse<Long> createResource(@AuthenticationPrincipal UserDetails user,
                                            @Valid @RequestBody ResourceRequest req){
        return ApiResponse.ok(resourceService.createResource(user.getUsername(), req));
    }

    // 자원 수정
    @PatchMapping("/{resourceId}")
    public ApiResponse<Long> updateResource(@AuthenticationPrincipal UserDetails user,
                                            @PathVariable Long resourceId,
                                            @Valid @RequestBody ResourceUpdateRequest req){
        resourceService.updateResource(user.getUsername(), resourceId, req);
        return ApiResponse.ok(null);
    }

    // 자원 비활성화
    @DeleteMapping("/{resourceId}")
    public ApiResponse<Long> deletedResource(@AuthenticationPrincipal UserDetails user,
                                             @PathVariable Long resourceId){
        resourceService.deleteResource(user.getUsername(), resourceId);
        return ApiResponse.ok(null);
    }

}
