package com.example.rpo.client;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class GhoEnvelope {

    @JsonProperty("value")
    private List<GhoResponse> value;

}
