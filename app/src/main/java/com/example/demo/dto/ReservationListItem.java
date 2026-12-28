package com.example.demo.dto;

import com.example.demo.common.ReservationStatus;
import com.example.demo.domain.Reservation;
import com.example.demo.domain.Resource;
import com.example.demo.domain.User;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ReservationListItem {

    private final String userName;
    private final String resourceName;
    private final ReservationStatus status;
    private final LocalDateTime startAt;
    private final LocalDateTime endAt;

    public ReservationListItem(Reservation r, Resource resource, User user){
        this.userName = user.getName();
        this.resourceName = resource.getName();
        this.status = r.getStatus();
        this.startAt = r.getStartAt();
        this.endAt = r.getEndAt();
    }

}
