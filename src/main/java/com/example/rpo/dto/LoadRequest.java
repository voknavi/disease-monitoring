package com.example.rpo.dto;

import lombok.Data;

@Data
public class LoadRequest {
    private String indicatorCode;
    private String countryCode;
    private String regionCode;
}
