package com.example.demo.dto;

import com.example.demo.domain.Resource;
import com.example.demo.domain.User;
import jakarta.validation.constraints.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ReservationRequest {

    @NotNull
    private Resource resource;

    @NotNull
    private LocalDateTime startAt;

    @NotNull
    private LocalDateTime endAt;

    @NotNull @Size(max = 255)
    private String purpose;

}
