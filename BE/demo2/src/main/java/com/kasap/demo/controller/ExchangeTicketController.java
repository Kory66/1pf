package com.kasap.demo.controller;

import com.kasap.demo.entity.ExchangeTicket;
import com.kasap.demo.service.ExchangeTicketService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/exchangetickets")
public class ExchangeTicketController {

    private final ExchangeTicketService service;

    public ExchangeTicketController(
            ExchangeTicketService service)
    {
        this.service = service;
    }

    @GetMapping
    public List<ExchangeTicket> getTickets(@RequestParam boolean usedb) {
        return service.getTickets(usedb);
    }
}