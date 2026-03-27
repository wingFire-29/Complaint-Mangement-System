package com.cms.service;

import com.cms.dto.ComplaintEvent;
import com.cms.dto.ComplaintRequest;
import com.cms.model.Complaint;
import com.cms.model.Customer;
import com.cms.repository.ComplaintRepository;
import com.cms.repository.CustomerRepository;
import com.cms.messaging.ComplaintNotificationProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ComplaintNotificationProducer notificationProducer;

    public Complaint submitComplaint(ComplaintRequest request) {
        // Find existing customer or create a dummy one if empty (for local testing without user registration flow)
        Customer customer = customerRepository.findById(request.getCustomerId())
            .orElseGet(() -> {
                Customer temp = new Customer();
                temp.setName("Guest User");
                temp.setEmail("guest@example.com");
                temp.setPhoneNumber("0000000000");
                return customerRepository.save(temp);
            });

        Complaint complaint = new Complaint();
        complaint.setTitle(request.getTitle());
        complaint.setDescription(request.getDescription());
        complaint.setCustomer(customer);
        
        Complaint saved = complaintRepository.save(complaint);
        
        // Send Async Event to queue
        ComplaintEvent event = new ComplaintEvent(
            saved.getId(), 
            saved.getTitle(), 
            customer.getEmail(), 
            saved.getStatus()
        );
        notificationProducer.sendComplaintNotification(event);
        
        return saved;
    }

    public Complaint getComplaint(Long id) {
        return complaintRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Complaint not found: " + id));
    }
}
