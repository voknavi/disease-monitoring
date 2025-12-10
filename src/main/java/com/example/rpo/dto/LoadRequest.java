package com.example.rpo.dto;

import lombok.Data;

@Data
public class LoadRequest {
    private String indicatorCode;
    private String countryCode; // можно null
    private String regionCode;  // можно null
}
