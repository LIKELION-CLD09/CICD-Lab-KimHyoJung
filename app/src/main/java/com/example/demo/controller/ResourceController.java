package com.example.demo.controller;

import com.example.demo.common.ApiResponse;
import com.example.demo.domain.Resource;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.ResourceListItem;
import com.example.demo.dto.ResourceResponse;
import com.example.demo.service.ResourceService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resources")
@RequiredArgsConstructor
public class ResourceController {

    private final ResourceService resourceService;

    // 자원 목록 조회
    @GetMapping
    public ApiResponse<PageResponse<ResourceListItem>> getResourceList(
            @ParameterObject
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable){
        return ApiResponse.ok(resourceService.getResourceList(pageable));
    }

    // 자원 상세 조회
    @GetMapping("/{resourceId}")
    public ApiResponse<ResourceResponse> getResourceInfo(@PathVariable Long resourceId){
        return ApiResponse.ok(resourceService.getResourceInfo(resourceId));
    }

}
