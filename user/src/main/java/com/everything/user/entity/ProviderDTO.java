package com.everything.user.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

// In User MS
@Getter
@Setter
@ToString
public class ProviderDTO {
    private Long id;
    private String name;
    private String serviceType;
    private Double price;
    private String city;

    // getters and setters
}

