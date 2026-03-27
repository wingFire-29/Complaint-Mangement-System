package com.cms.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "support_agents")
@Getter
@Setter
public class SupportAgent extends User {
    private String department;
    
    @Override
    public String getRoleName() {
        return "AGENT";
    }
}
