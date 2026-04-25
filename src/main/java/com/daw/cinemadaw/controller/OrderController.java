package com.daw.cinemadaw.controller;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.daw.cinemadaw.domain.cinema.Screening;
import com.daw.cinemadaw.domain.cinema.Seat;
import com.daw.cinemadaw.domain.ticket.Order;
import com.daw.cinemadaw.domain.ticket.Ticket;
import com.daw.cinemadaw.service.TicketService;

import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;

@Controller
public class OrderController {

    private final TicketService ticketService;

    public OrderController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/client/order/create")
    public String createOrder(@RequestParam Long screeningId, 
                             @RequestParam List<Long> seatIds, 
                             Principal principal,
                             HttpSession session,
                             Model model) {
        
        if (principal == null) return "redirect:/login";

        Map<Long, List<Long>> tempCart = new HashMap<>();
        tempCart.put(screeningId, seatIds);
        String username = principal.getName();

        try {
            // Llamamos al servicio que tiene toda la lógica
            Order order = ticketService.crearOrderTickets(tempCart, username);
            model.addAttribute("order", order);
            session.removeAttribute("cart"); // Limpiamos el carrito si la compra va bien
            return "ticket/order-ticket";
        } catch (RuntimeException e) {
            session.removeAttribute("cart"); // Regla README: vaciar por "tardón"
            return "redirect:/client/cart?error=occupied";
        }
    }
}