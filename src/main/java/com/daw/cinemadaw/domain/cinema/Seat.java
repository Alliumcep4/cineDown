package com.daw.cinemadaw.domain.cinema;

import jakarta.persistence.Column; 
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String seatRow;     
    @Column
    private int number;     
    @Column
    private int x; 
    @Column
    private int y; 
    @Column
    private boolean state; 
    @Column
    @Enumerated(EnumType.STRING)
    private SeatType type = SeatType.STANDARD;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;
    
    public Seat() {
    }

    public Seat(String seatRow, int number, int x, int y, SeatType type, boolean state) {
        this.seatRow = seatRow;
        this.number = number;
        this.x = x;
        this.y = y;
        this.type = type;
        this.state = state;
    }

    @Override
    public String toString() {
        return "Seat [id=" + id + ", seatRow=" + seatRow + "]";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSeatRow() {
        return seatRow;
    }

    public void setSeatRow(String seatRow) {
        this.seatRow = seatRow;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }

    public SeatType getType() {
        return type;
    }

    public void setType(SeatType type) {
        this.type = type;
    } 

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}