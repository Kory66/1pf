package com.kasap.demo.service;

import com.kasap.demo.entity.ExchangeTicket;
import com.kasap.demo.repository.ExchangeTicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class ExchangeTicketService {

    private final ExchangeTicketRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();

    public ExchangeTicketService(ExchangeTicketRepository repository) {
        this.repository = repository;
    }

    public List<ExchangeTicket> getTickets(boolean usedb) {
        if (usedb) {
            return repository.findAll();
        } else {
            ExchangeTicket[] tickets = restTemplate.getForObject(
                    "https://webapi.developers.erstegroup.com/api/csas/public/sandbox/v2/rates/exchangerates?web-api-key=c52a0682-4806-4903-828f-6cc66508329e",
                    ExchangeTicket[].class
            );
            return Arrays.asList(tickets);
        }
    }
}