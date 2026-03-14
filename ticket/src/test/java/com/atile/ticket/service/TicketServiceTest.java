package com.atile.ticket.service;

import com.atile.ticket.model.Ticket;
import com.atile.ticket.model.TicketStatus;
import com.atile.ticket.repository.TicketRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TicketServiceTest {
    @Mock
    private TicketRepository repository;

    @InjectMocks
    private TicketService service;

    @Test
    @DisplayName("Should create an OPEN status ticket")
    void deveCriarTicketComSucesso() {
        String title = "Error test";
        String desc = "Error desc";
        Ticket savedTicket = new Ticket(title, desc);
        savedTicket.setId(1L);

        when(repository.save(any(Ticket.class))).thenReturn(savedTicket);

        Ticket res = service.create(title, desc);

        assertNotNull(res);
        assertEquals(1L, res.getId());
        assertEquals(title, res.getTitle());
        assertEquals(TicketStatus.OPEN, res.getStatus());

        verify(repository, times(1)).save(any(Ticket.class));
    }

    @Test
    @DisplayName("Should list all tickets")
    void shouldListAllTickets() {
        Ticket ticket1 = new Ticket("Ticket 1", "Desc 1");
        Ticket ticket2 = new Ticket("Ticket 2", "Desc 2");
        when(repository.findAll()).thenReturn(List.of(ticket1, ticket2));

        List<Ticket> res = service.listAll();

        assertEquals(2, res.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should update an existent ticket status")
    void shouldUpdateTicketStatus() {
        Ticket hasTicket = new Ticket("Test", "Test");
        hasTicket.setId(1L);
        hasTicket.setStatus(TicketStatus.OPEN);

        when(repository.findById(1L)).thenReturn(Optional.of(hasTicket));
        when(repository.save(any(Ticket.class))).thenReturn(hasTicket);

        Optional<Ticket> res = service.updateStatus(1L, TicketStatus.IN_PROGRESS);

        assertTrue(res.isPresent());
        assertEquals(TicketStatus.IN_PROGRESS, res.get().getStatus());
    }
}