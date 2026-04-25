package com.daw.cinemadaw.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.daw.cinemadaw.domain.cinema.Screening;
import com.daw.cinemadaw.domain.cinema.Seat;
import com.daw.cinemadaw.dto.CartItemDTO;
import com.daw.cinemadaw.repository.ScreeningRepository;
import com.daw.cinemadaw.repository.SeatRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class CartController {

    private final ScreeningRepository screeningRepository;
    private final SeatRepository seatRepository;

    public CartController(ScreeningRepository screeningRepository, SeatRepository seatRepository) {
        this.screeningRepository = screeningRepository;
        this.seatRepository = seatRepository;
    }

    private Map<Long, List<Long>> getCartFromSession(HttpSession session) {
        Map<Long, List<Long>> cart = (Map<Long, List<Long>>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    @GetMapping("/client/cart")
    public String viewCart(HttpSession session, Model model) {
        Map<Long, List<Long>> cart = getCartFromSession(session);

        List<CartItemDTO> cartItems = new ArrayList<>();
        double totalPrice = 0.0;

        for (Map.Entry<Long, List<Long>> entry : cart.entrySet()) {
            Screening screening = screeningRepository.findById(entry.getKey()).orElse(null);
            if (screening == null) continue;

            List<Seat> seats = new ArrayList<>();
            for (Long seatId : entry.getValue()) {
                seatRepository.findById(seatId).ifPresent(seats::add);
            }
            cartItems.add(new CartItemDTO(screening, seats));
            
            totalPrice = totalPrice + (screening.getPrice() * seats.size());
        }

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("totalPrice", totalPrice);
        return "client/cart";
    }

    @PostMapping("/client/cart/remove")
    public String removeFromCart(@RequestParam("screeningId") Long screeningId, HttpSession session) {
        Map<Long, List<Long>> cart = getCartFromSession(session);
        cart.remove(screeningId);
        session.setAttribute("cart", cart);
        return "redirect:/client/cart";
    }

    @PostMapping("/client/cart/edit")
    public String editCart(@RequestParam("screeningId") Long screeningId, HttpSession session) {
        return "redirect:/client/screening/" + screeningId + "/seats";
    }
}
