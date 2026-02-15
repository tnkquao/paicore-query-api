package com.paicore.query_api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CdrQueryRequest {
    @NotNull
    private LocalDateTime recordDateStart;

    @NotNull
    private LocalDateTime recordDateEnd;

    private String msisdn;
    private String imsi;

    @Min(0)
    private Integer page = 0;

    @Min(1)
    @Max(500)
    private Integer size = 50;

    private String sortBy = "recordDate";
    private String sortDirection = "DESC";
}
