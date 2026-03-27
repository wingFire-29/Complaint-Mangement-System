package com.cms.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "customers")
@Getter
@Setter
public class Customer extends User {
    private String phoneNumber;
    
    @Override
    public String getRoleName() {
        return "CUSTOMER";
    }
}
