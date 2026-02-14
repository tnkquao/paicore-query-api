package com.paicore.query_api.controller;


import com.paicore.query_api.services.CdrQueryService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/cdr")
@RequiredArgsConstructor
public class CdrQueryController {

    private final CdrQueryService service;

}
