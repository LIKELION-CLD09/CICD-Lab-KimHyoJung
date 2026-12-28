package com.example.demo.repository;

import com.example.demo.common.ResourceStatus;
import com.example.demo.domain.Resource;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ResourceRepository extends JpaRepository<Resource, Long> {

    // 락킹
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Resource> findById(@Param("id") Long id);

    Page<Resource> findByStatusNot(ResourceStatus status, Pageable pageable);

    boolean existsBySerialNumber(String serialNumber);

    boolean existsBySerialNumberAndIdNot(String serialNumber, Long id);

}
