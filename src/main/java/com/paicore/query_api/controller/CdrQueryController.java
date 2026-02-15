package com.paicore.query_api.controller;

import com.paicore.query_api.dto.CdrQueryResponse;
import com.paicore.query_api.entity.CallDetailRecord;
import com.paicore.query_api.dto.CdrQueryRequest;
import com.paicore.query_api.services.CdrQueryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cdr")
@RequiredArgsConstructor
public class CdrQueryController {

    private final CdrQueryService service;

    @PostMapping("/query")
    public ResponseEntity<Page<CdrQueryResponse>> query(@Valid @RequestBody CdrQueryRequest request) {
        return ResponseEntity.ok(service.search(request));
    }
}
