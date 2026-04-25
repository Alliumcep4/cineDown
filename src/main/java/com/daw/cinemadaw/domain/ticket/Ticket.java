package com.daw.cinemadaw.domain.ticket;

import com.daw.cinemadaw.domain.cinema.Screening;
import com.daw.cinemadaw.domain.cinema.Seat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(uniqueConstraints = {@UniqueConstraint(columnNames = {"screening_id", "seat_id"})})

public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 
    
    @Column(nullable = false)
    private double preu; 

    @ManyToOne
    @JoinColumn(name = "seat_id") 
    private Seat seat;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order; 

    @ManyToOne
    @JoinColumn(name = "screening_id")
    private Screening screening;
    
    public Ticket() {
    }

    public Ticket(Long id, double preu, Seat seat, Order order, Screening screening) {
        this.id = id;
        this.preu = preu;
        this.seat = seat;
        this.order = order;
        this.screening = screening;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getPreu() {
        return preu;
    }

    public void setPreu(double preu) {
        this.preu = preu;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Screening getScreening() {
        return screening;
    }

    public void setScreening(Screening screening) {
        this.screening = screening;
    }
public void copiarPrecioDeSesion() {
    if (this.screening != null) {
        this.preu = this.screening.getPrice();
    }
}
}