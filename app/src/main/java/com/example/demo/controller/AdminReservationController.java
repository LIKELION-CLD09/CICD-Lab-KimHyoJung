package com.example.demo.controller;

import com.example.demo.common.ApiResponse;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.ReservationListItem;
import com.example.demo.dto.ReservationRejectRequest;
import com.example.demo.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/reservations")
@RequiredArgsConstructor
public class AdminReservationController {

    private final ReservationService reservationService;

    // 전체 예약 목록 조회
    @GetMapping
    public ApiResponse<PageResponse<ReservationListItem>> getReservationList(
            @ParameterObject
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable){
        return ApiResponse.ok(reservationService.getReservationList(pageable));
    }

    // 예약 승인
    @PatchMapping("/{reservationId}/approve")
    public ApiResponse<Long> approveReservation(@PathVariable Long reservationId){
        reservationService.approveReservation(reservationId);
        return ApiResponse.ok(null);
    }

    // 예약 반려
    @PatchMapping("/{reservationId}/reject")
    public ApiResponse<Long> rejectReservation(@PathVariable Long reservationId,
                                               @Valid @RequestBody ReservationRejectRequest req){
        reservationService.rejectReservation(reservationId, req);
        return ApiResponse.ok(null);
    }

    // 반납 확인
    @PatchMapping("/{reservationId}/complete")
    public ApiResponse<Long> completeReservation(@PathVariable Long reservationId){
        reservationService.completeReservation(reservationId);
        return ApiResponse.ok(null);
    }

    // 예약 노쇼 처리
    @PatchMapping("/{reservationId}/noShow")
    public ApiResponse<Long> noShowReservation(@PathVariable Long reservationId){
        reservationService.noShowReservation(reservationId);
        return ApiResponse.ok(null);
    }

}
