package com.example.demo.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@NoArgsConstructor
public class ReservationRejectRequest {

    @NotBlank(message = "거절 사유를 입력해 주세요.") @Size(max = 255)
    private String rejectReson;

}
