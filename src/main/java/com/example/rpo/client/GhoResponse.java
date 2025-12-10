package com.example.rpo.client;

import com.example.rpo.entity.Disease;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.time.OffsetDateTime;

import java.time.LocalDateTime;

@Data
public class GhoResponse {

    @JsonProperty("Id")
    private Long id;

    @JsonProperty("IndicatorCode")
    private String indicatorCode;

    @JsonProperty("SpatialDim")
    private String spatialDim; // страна

    @JsonProperty("ParentLocationCode")
    private String parentLocationCode; // регион

    @JsonProperty("TimeDimType")
    private String timeDimType;

    @JsonProperty("TimeDim")
    private Integer timeDim;

    @JsonProperty("NumericValue")
    private Long numericValue;

    @JsonProperty("Date")
    private OffsetDateTime recordDate;

    @JsonProperty("TimeDimensionBegin")
    private OffsetDateTime timeBegin;

    @JsonProperty("TimeDimensionEnd")
    private OffsetDateTime timeEnd;

    public Disease toDisease() {
        Disease disease = new Disease();
        disease.setId(null);
        disease.setIndicatorCode(indicatorCode);
        disease.setCountryCode(spatialDim);
        disease.setRegionCode(parentLocationCode);
        disease.setTimeDimType(timeDimType);
        disease.setTimeDim(timeDim);
        disease.setNumericValue(numericValue);
        disease.setRecordDate(recordDate);
        disease.setTimeBegin(timeBegin);
        disease.setTimeEnd(timeEnd);
        return disease;
    }
}
