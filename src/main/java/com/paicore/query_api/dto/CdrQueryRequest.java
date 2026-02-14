package com.paicore.query_api.dto;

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
}
