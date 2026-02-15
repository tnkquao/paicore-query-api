package com.paicore.query_api.repository;

import com.paicore.query_api.entity.CallDetailRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CallDetailRecordRepository extends JpaRepository<CallDetailRecord, Long> {

    @Query("""
        SELECT c
        FROM CallDetailRecord c
        WHERE c.recordDate BETWEEN :start AND :end
        AND (:msisdn IS NULL OR c.msisdn = :msisdn)
        AND (:imsi IS NULL OR c.imsi = :imsi)
    """)
    Page<CallDetailRecord> search(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            @Param("msisdn") String msisdn,
            @Param("imsi") String imsi,
            Pageable pageable
    );
}