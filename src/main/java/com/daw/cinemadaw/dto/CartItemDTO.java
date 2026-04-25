package com.daw.cinemadaw.dto;

import java.util.List;

import com.daw.cinemadaw.domain.cinema.Screening;
import com.daw.cinemadaw.domain.cinema.Seat;

public class CartItemDTO {
    private Screening screening;
    private List<Seat> seats;

    public CartItemDTO() {
    }

    public CartItemDTO(Screening screening, List<Seat> seats) {
        this.screening = screening;
        this.seats = seats;
    }

    public Screening getScreening() {
        return screening;
    }

    public void setScreening(Screening screening) {
        this.screening = screening;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }
}
