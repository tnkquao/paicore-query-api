package com.paicore.query_api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "call_detail_records")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class CallDetailRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "record_date", nullable = false)
    private LocalDateTime recordDate;

    @Column(name = "msisdn", nullable = false, length = 20)
    private String msisdn;

    @Column(name = "imsi", nullable = false, length = 20)
    private String imsi;

}