package com.example.demo.domain;

import com.example.demo.common.ReservationStatus;
import com.example.demo.dto.ReservationRejectRequest;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Reservation {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resource_id", nullable = false)
    private Resource resource;

    @Column(nullable = false)
    private LocalDateTime startAt;

    @Column(nullable = false)
    private LocalDateTime endAt;

    @Column(nullable = false)
    private String purpose;

    @Column(nullable = false)
    private ReservationStatus status;

    @Column
    private String rejectReason;

    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public void cancle() { this.status = ReservationStatus.CANCELED; }
    public void approve() { this.status = ReservationStatus.CONFIRMED; }
    public void reject(ReservationRejectRequest req) {
        this.rejectReason = req.getRejectReson();
        this.status = ReservationStatus.REJECTED;
    }
    public void complete() { this.status = ReservationStatus.COMPLETED; }
    public void noShow() { this.status = ReservationStatus.NO_SHOW; }

}
