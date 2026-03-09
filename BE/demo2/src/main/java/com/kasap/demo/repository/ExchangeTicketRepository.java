package com.kasap.demo.repository;

import com.kasap.demo.entity.ExchangeTicket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExchangeTicketRepository extends JpaRepository<ExchangeTicket, String> {
}