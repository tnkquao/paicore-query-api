package com.paicore.query_api.services;

import com.paicore.query_api.repository.CallDetailRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CdrQueryService {

    private final CallDetailRecordRepository repository;


}
