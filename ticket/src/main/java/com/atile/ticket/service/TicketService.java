package com.atile.ticket.service;

import com.atile.ticket.model.Ticket;
import com.atile.ticket.model.TicketStatus;
import com.atile.ticket.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService {
    private final TicketRepository repository;

    public TicketService(TicketRepository repository) {
        this.repository = repository;
    }

    public Ticket create(String title, String description) {
        Ticket ticket = new Ticket(title, description);
        return repository.save(ticket);
    }

    public List<Ticket> listAll() {
        return repository.findAll();
    }

    public Optional<Ticket> findById(Long id) {
        return repository.findById(id);
    }

    public Optional<Ticket> updateStatus(Long id, TicketStatus status) {
        return repository.findById(id).map(ticket -> {
            ticket.setStatus(status);
            return repository.save(ticket);
        });
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}