package com.example.event.repository;

import com.example.event.model.SupportTicket;
import com.example.event.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SupportTicketRepository extends JpaRepository<SupportTicket, Long> {
    List<SupportTicket> findByCustomer(User customer);
}
