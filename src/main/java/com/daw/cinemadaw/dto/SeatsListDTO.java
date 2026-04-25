package com.daw.cinemadaw.dto;

import java.util.List;

public class SeatsListDTO {
    public SeatsListDTO() {
    }
    
    List<Long> seats; 
    public List<Long> getSeats() {
        return seats;
    }

    public void setSeats(List<Long> seats) {
        this.seats = seats; 
    }

    
}
