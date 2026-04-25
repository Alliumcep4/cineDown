package com.daw.cinemadaw.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.daw.cinemadaw.domain.cinema.Screening;
import com.daw.cinemadaw.domain.cinema.Seat;
import com.daw.cinemadaw.domain.ticket.Order;
import com.daw.cinemadaw.domain.ticket.Ticket;
import com.daw.cinemadaw.repository.OrderRepository;
import com.daw.cinemadaw.repository.ScreeningRepository;
import com.daw.cinemadaw.repository.SeatRepository;
import com.daw.cinemadaw.repository.TicketRepository;

@Service
public class TicketService {
  private final ScreeningRepository screeningRepository;
    private final SeatRepository seatRepository;
    private final TicketRepository ticketRepository;
    private final OrderRepository orderRepository;

    public TicketService(ScreeningRepository screeningRepository, SeatRepository seatRepository, TicketRepository ticketRepository, OrderRepository orderRepository) {
        this.screeningRepository = screeningRepository;
        this.seatRepository = seatRepository;
        this.ticketRepository = ticketRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Order crearOrderTickets(Map<Long, List<Long>> cart, String username) {
        Order order = new Order();
        order.setUsername(username);
        order.setDataHora(LocalDateTime.now());
        order.setEstado("COMPLETED");
        
        double importeTotal = 0;
        List<Ticket> llistaTickets = new ArrayList<>();

        for (Long screeningId : cart.keySet()) {
            Screening screening = screeningRepository.findById(screeningId).get();
            List<Long> seatIds = cart.get(screeningId);

            for (Long seatId : seatIds) {
                if (!ticketRepository.existsByScreeningIdAndSeatId(screeningId, seatId)) {
                    Seat seat = seatRepository.findById(seatId).get();
                    
                    Ticket t = new Ticket();
                    t.setOrder(order);
                    t.setScreening(screening);
                    t.setSeat(seat);
                    t.copiarPrecioDeSesion();
                    
                    importeTotal = importeTotal + t.getPreu();
                    llistaTickets.add(t);
                }
            }
        }

        if (llistaTickets.size() == 0) {
            throw new RuntimeException("El seient ja no està disponible, tria'n un altre");
        }

        order.setImporte(importeTotal);
        order.setTickets(llistaTickets);
        
        Order resultado = orderRepository.save(order);
        
        for (Ticket t : llistaTickets) {
            ticketRepository.save(t);
        }
        
        return resultado;
    }

    public List<Long> getOccupiedSeatsByScreeningId(Long screeningId) {
        return ticketRepository.findByScreeningId(screeningId).stream()
                .map(ticket -> ticket.getSeat().getId())
                .toList();
    }
}
