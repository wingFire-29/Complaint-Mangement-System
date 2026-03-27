package com.cms.dto;

import lombok.Data;

@Data
public class ComplaintRequest {
    private Long customerId;
    private String title;
    private String description;
}
