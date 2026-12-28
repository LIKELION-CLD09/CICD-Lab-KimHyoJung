package com.example.demo.repository;

import com.example.demo.common.ReservationStatus;
import com.example.demo.domain.Reservation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("SELECT COUNT(r) > 0 " +
            "FROM Reservation r " +
            "WHERE r.resource.id = :resourceId " +
            "AND r.status IN :status " +
            "AND r.startAt < :endAt " +
            "AND r.endAt > :startAt")
    boolean existsByReservation(@Param("resourceId") Long resourceId,
                                @Param("startAt") LocalDateTime startAt,
                                @Param("endAt") LocalDateTime endAt,
                                @Param("status") List<ReservationStatus> status);

    Page<Reservation> findByUser_Email(String email, Pageable pageable);


}
