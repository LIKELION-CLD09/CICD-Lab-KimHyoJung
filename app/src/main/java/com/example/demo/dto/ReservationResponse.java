package com.example.demo.dto;

import com.example.demo.common.ReservationStatus;
import com.example.demo.domain.Reservation;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ReservationResponse {

    private final String userName;
    private final String resourceName;
    private final String purpose;
    private final ReservationStatus status;
    private final String rejectReason;
    private final LocalDateTime startAt;
    private final LocalDateTime endAt;

    public ReservationResponse(Reservation r){
        this.userName = r.getUser().getName();
        this.resourceName = r.getResource().getName();
        this.purpose = r.getPurpose();
        this.status = r.getStatus();
        this.rejectReason = r.getRejectReason();
        this.startAt = r.getStartAt();
        this.endAt = r.getEndAt();
    }

}
