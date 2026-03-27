package com.cms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComplaintEvent implements Serializable {
    private Long complaintId;
    private String title;
    private String customerEmail;
    private String status;
}
