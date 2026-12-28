package com.example.demo.controller;

import com.example.demo.common.ApiResponse;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.ReservationListItem;
import com.example.demo.dto.ReservationRequest;
import com.example.demo.dto.ReservationResponse;
import com.example.demo.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    // 예약 신청
    @PostMapping
    public ApiResponse<Long> createReservation(@AuthenticationPrincipal UserDetails user,
                                               @Valid @RequestBody ReservationRequest req){
        return ApiResponse.ok(reservationService.createReservation(user.getUsername(), req));
    }

    // 예약 상세 조회
    @GetMapping("/{reservationId}")
    public ApiResponse<ReservationResponse> getReservationInfo(@PathVariable Long reservationId){
        return ApiResponse.ok(reservationService.getReservationInfo(reservationId));
    }

    // 본인 예약 목록 조회
    @GetMapping
    public ApiResponse<PageResponse<ReservationListItem>> getMyReservationList(
            @AuthenticationPrincipal UserDetails user,
            @ParameterObject
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return ApiResponse.ok(reservationService.getMyReservationList(user.getUsername(), pageable));
    }

    // 예약 취소
    @PatchMapping("/{reservationId}/cancle")
    public ApiResponse<Long> cancleReservation(@AuthenticationPrincipal UserDetails user,
                                               @PathVariable Long reservationId){
        reservationService.cancleReservation(user.getUsername(), reservationId);
        return ApiResponse.ok(null);
    }

}
