package com.daw.cinemadaw.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.daw.cinemadaw.domain.cinema.Screening;
import com.daw.cinemadaw.domain.cinema.Seat;
import com.daw.cinemadaw.domain.ticket.Order;
import com.daw.cinemadaw.dto.SeatsListDTO;
import com.daw.cinemadaw.repository.ScreeningRepository;
import com.daw.cinemadaw.service.TicketService;

import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;

@Controller
public class CurrentMoviesController {

    private ScreeningRepository screeningRepository;
    private TicketService ticketService;

    public CurrentMoviesController(ScreeningRepository screeningRepository, TicketService ticketService) {
        this.screeningRepository = screeningRepository;
        this.ticketService = ticketService;
    }

    @GetMapping("/screenings/seats/{id}")
    public String selectSeats(@PathVariable Long id, Model model, HttpSession session) {
        return selectSeatsClient(id, model, session);
    }

    @GetMapping("/client/screening/{id}/seats")
    public String selectSeatsClient(@PathVariable Long id, Model model, HttpSession session) {

        Optional<Screening> screeningOptional = screeningRepository.findById(id);

        if (screeningOptional.isEmpty()) {
            return "redirect:/client/cartelera";
        }

        Screening screening = screeningOptional.get();

        List<Seat> allSeats = screening.getRoom().getSeats();

        allSeats.sort((s1, s2) -> {
            int rowCompare = s1.getSeatRow().compareTo(s2.getSeatRow());
            if (rowCompare != 0) return rowCompare;
            return Integer.compare(s1.getNumber(), s2.getNumber());
        });

        Map<String, List<Seat>> seatsByRow = new HashMap<>();
        for (Seat seat : allSeats) {
            String rowName = seat.getSeatRow();
            if (!seatsByRow.containsKey(rowName)) {
                seatsByRow.put(rowName, new ArrayList<>());
            }
            seatsByRow.get(rowName).add(seat);
        }

        Map<Long, List<Long>> cart = (Map<Long, List<Long>>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
        }

        SeatsListDTO seatsListDTO = new SeatsListDTO();
        List<Long> savedSeats = cart.get(id);
        if (savedSeats != null) {
            seatsListDTO.setSeats(savedSeats);
        }

        List<Long> seatsOcupats = ticketService.getOccupiedSeatsByScreeningId(id);

        model.addAttribute("seatsByRow", seatsByRow);
        model.addAttribute("selectedSeats", seatsListDTO);
        model.addAttribute("screening", screening);
        model.addAttribute("seatsOcupats", seatsOcupats);
        return "client/seats";
    }

    @PostMapping("/screenings/seats/confirm/{id}")
    public String confirmSeats(@PathVariable Long id,
            @ModelAttribute("selectedSeats") SeatsListDTO selectedSeats,
            Model model,
            HttpSession session) {
        return confirmSeatsClient(id, selectedSeats, model, session);
    }

    @PostMapping("/client/screening/{id}/seats")
    public String confirmSeatsClient(@PathVariable Long id,
            @ModelAttribute("selectedSeats") SeatsListDTO selectedSeats,
            Model model,
            HttpSession session) {

        System.out.println("Seient seleccionar a la projecció " + id + ": " + selectedSeats.getSeats());

        Map<Long, List<Long>> cart = (Map<Long, List<Long>>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
        }

        cart.put(id, selectedSeats.getSeats());
        session.setAttribute("cart", cart);

        System.out.println("Carrito actualizat: " + cart);

        return "redirect:/client/cartelera";
    }
        
    @GetMapping("/cart/checkout")
    @Transactional
public String checkout(HttpSession session, Model model, @AuthenticationPrincipal UserDetails userDetails) {
    
    if (userDetails == null) return "redirect:/login"; 

    String username = userDetails.getUsername();
    Map<Long, List<Long>> cart = (Map<Long, List<Long>>) session.getAttribute("cart");
    
    if (cart == null || cart.isEmpty()) return "redirect:/client/cartelera";

    try {
        Order order = ticketService.crearOrderTickets(cart, username);
        model.addAttribute("order", order);
        session.removeAttribute("cart");
        return "ticket/order-ticket";
    } catch (RuntimeException e) {
        session.removeAttribute("cart");
        return "redirect:/client/cart?error=occupied";
    }
}
}
