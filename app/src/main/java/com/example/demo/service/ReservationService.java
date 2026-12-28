package com.example.demo.service;

import com.example.demo.common.ReservationStatus;
import com.example.demo.common.ResourceStatus;
import com.example.demo.common.exception.DuplicationException;
import com.example.demo.common.exception.NoAuthorityException;
import com.example.demo.common.exception.NotFoundException;
import com.example.demo.domain.Reservation;
import com.example.demo.domain.Resource;
import com.example.demo.domain.User;
import com.example.demo.dto.*;
import com.example.demo.repository.ReservationRepository;
import com.example.demo.repository.ResourceRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ResourceRepository resourceRepository;
    private final UserRepository userRepository;

    // 예약 등록
    @Transactional
    public Long createReservation(String email, ReservationRequest req){

        // 유저 검증
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("계정을 찾을 수 없습니다."));

        // 리소스 검증
        Resource resource = resourceRepository.findById(req.getResource().getId())
                .orElseThrow(() -> new NotFoundException("자원을 찾을 수 없습니다."));

        // 시간 검증
        if(reservationRepository.existsByReservation(
                req.getResource().getId(), req.getStartAt(), req.getEndAt(),
                List.of(ReservationStatus.PENDING, ReservationStatus.CONFIRMED)))
            throw new DuplicationException("해당 시간에는 예약할 수 없습니다.");

        // 자원 검증
        if(req.getResource().getStatus() != ResourceStatus.AVAILABLE)
            throw new DuplicationException("해당 자원은 예약할 수 없는 상태입니다.");

        Reservation reservation = Reservation.builder()
                .user(user)
                .resource(req.getResource())
                .status(ReservationStatus.PENDING)
                .startAt(req.getStartAt())
                .endAt(req.getEndAt())
                .purpose(req.getPurpose())
                .build();

        return reservationRepository.save(reservation).getId();

    }

    // 예약 상세 조회
    @Transactional
    public ReservationResponse getReservationInfo(Long reservationId){

        Reservation reservation = checkReservation(reservationId);

        return new ReservationResponse(reservation);
    }

    // 본인 예약 목록 조회
    @Transactional
    public PageResponse<ReservationListItem> getMyReservationList(String email, Pageable pageable){

        Page<Reservation> page = reservationRepository.findByUser_Email(email, pageable);

        return new PageResponse<>(
                page.map(r -> new ReservationListItem(r, r.getResource(), r.getUser())));

    }

    // 전체 예약 목록 조회
    @Transactional
    public PageResponse<ReservationListItem> getReservationList(Pageable pageable){

        Page<Reservation> page = reservationRepository.findAll(pageable);

        return new PageResponse<>(
                page.map(r -> new ReservationListItem(r, r.getResource(), r.getUser())));

    }

    // 예약 취소
    @Transactional
    public void cancleReservation(String email, Long reservationId){

        Reservation reservation = checkReservation(reservationId);
        checkAuthority(email, reservation);

        // 시간 검증
        if(!reservation.getStartAt().isAfter(LocalDateTime.now()))
            throw new DuplicationException("이용시작 전에만 취소할 수 있습니다.");

        // 상태 검증
        if(reservation.getStatus() != ReservationStatus.PENDING
           && reservation.getStatus() != ReservationStatus.CONFIRMED)
            throw new DuplicationException("예약 대기, 승인 상태에서만 취소할 수 있습니다.");

        reservation.cancle();

    }

    // 예약 승인
    @Transactional
    public void approveReservation(Long reservationId){

        Reservation reservation = checkReservation(reservationId);

        if(reservation.getStatus() != ReservationStatus.PENDING)
            throw new DuplicationException("예약 신청 상태에서만 승인할 수 있습니다.");

        reservation.getResource().isUnvailable();
        reservation.approve();

    }

    // 예약 반려
    @Transactional
    public void rejectReservation(Long reservationId, ReservationRejectRequest req){

        Reservation reservation = checkReservation(reservationId);

        if(reservation.getStatus() != ReservationStatus.PENDING
            && reservation.getStatus() != ReservationStatus.CONFIRMED)
            throw new DuplicationException("현재 상태에서 반려할 수 없습니다.");

        reservation.reject(req);

    }

    // 예약 반납 확인
    @Transactional
    public void completeReservation(Long reservationId){

        Reservation reservation = checkReservation(reservationId);

        if(reservation.getStatus() != ReservationStatus.CONFIRMED)
            throw new DuplicationException("현재 상태에서 반납할 수 없습니다.");

        reservation.getResource().isAvailable();
        reservation.complete();

    }

    // 예약 노쇼 처리
    @Transactional
    public void noShowReservation(Long reservationId){

        Reservation reservation = checkReservation(reservationId);

        if(reservation.getStatus() != ReservationStatus.CONFIRMED)
            throw new DuplicationException("현재 상태에서 노쇼 처리할 수 없습니다.");

        reservation.noShow();

    }

    // ----------------------- Validate -----------------------

    // 예약 존재 확인
    private Reservation checkReservation(Long id){

        return reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("예약을 찾을 수 없습니다."));

    }

    // 자원 권한 검증
    private void checkAuthority(String email, Reservation reservation){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("계정을 찾을 수 없습니다."));

        if(!reservation.getUser().getId().equals(user.getId()))
            throw new NoAuthorityException("본인의 예약만 취소할 수 있습니다.");

    }

}
