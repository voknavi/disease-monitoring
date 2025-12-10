package com.example.rpo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

@Data
@Table("country")
public class Country {

    @Id
    private String code;

    @Column("name")
    private String name;

    @Column("region_code")
    private String regionCode;

    @Column("is_locked")
    private Boolean isLocked;
}
