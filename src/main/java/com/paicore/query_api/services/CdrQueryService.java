package com.paicore.query_api.services;

import com.paicore.query_api.dto.CdrQueryRequest;
import com.paicore.query_api.dto.CdrQueryResponse;
import com.paicore.query_api.entity.CallDetailRecord;
import com.paicore.query_api.exceptions.InvalidDateRangeException;
import com.paicore.query_api.repository.CallDetailRecordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CdrQueryService {

    private final CallDetailRecordRepository repository;

    public Page<CdrQueryResponse> search(final CdrQueryRequest request) {

        if (request.getRecordDateStart().isAfter(request.getRecordDateEnd())) {
            throw new InvalidDateRangeException(
                    "record_date_start must not be after record_date_end. " +
                            "Received start=" + request.getRecordDateStart() +
                            ", end=" + request.getRecordDateEnd()
            );
        }

        log.info("CDR Query | start={} | end={} | msisdn={} | imsi={}",
                request.getRecordDateStart(),
                request.getRecordDateEnd(),
                request.getMsisdn() != null ? request.getMsisdn() : "(any)",
                request.getImsi()   != null ? request.getImsi()   : "(any)"
        );

        Sort sort = Sort.by(
                Sort.Direction.fromString(request.getSortDirection()),
                request.getSortBy()
        );

        Pageable pageable = PageRequest.of(
                request.getPage(),
                request.getSize(),
                sort
        );

        return repository.search(
                request.getRecordDateStart(),
                request.getRecordDateEnd(),
                request.getMsisdn(),
                request.getImsi(),
                pageable
                )
                .map(this::toResponse);
    }

    private CdrQueryResponse toResponse(CallDetailRecord entity) {
        return new CdrQueryResponse(
                entity.getRecordDate(),
                entity.getMsisdn(),
                entity.getImsi()
        );
    }
}
