package com.example.rpo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

@Data
@Table("region")
public class Region {

    @Id
    private String code;

    @Column("name")
    private String name;
}
