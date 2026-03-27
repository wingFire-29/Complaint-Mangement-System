package com.cms.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/salesforce")
public class SalesforceWebhookController {

    // Demonstrates integration endpoint matching the JD's preference for Salesforce ecosystem
    @PostMapping("/sync")
    public Map<String, String> syncToSalesforce(@RequestBody Map<String, Object> payload) {
        System.out.println("Received sync request from CMS to Salesforce: " + payload);
        
        Map<String, String> response = new HashMap<>();
        response.put("status", "SUCCESS");
        response.put("message", "Simulated Sync to Salesforce Ecosystem completed");
        
        return response;
    }
}
