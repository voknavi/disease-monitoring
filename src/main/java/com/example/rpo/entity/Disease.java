package com.example.rpo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Data
@Table("disease")
public class Disease {

    @Id
    private Long id;

    @Column("indicator_code")
    private String indicatorCode;

    @Column("country_code")
    private String countryCode;

    @Column("region_code")
    private String regionCode;

    @Column("time_dim_type")
    private String timeDimType;

    @Column("time_dim")
    private Integer timeDim;

    @Column("numeric_value")
    private Long numericValue;

    @Column("record_date")
    private OffsetDateTime recordDate;

    @Column("time_begin")
    private OffsetDateTime timeBegin;

    @Column("time_end")
    private OffsetDateTime timeEnd;
}
