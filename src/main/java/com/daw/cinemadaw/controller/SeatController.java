package com.daw.cinemadaw.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.daw.cinemadaw.domain.cinema.Room;
import com.daw.cinemadaw.domain.cinema.Seat;
import com.daw.cinemadaw.repository.RoomRepository;
import com.daw.cinemadaw.repository.SeatRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/seats")
public class SeatController {

    private RoomRepository roomRepository;
    private SeatRepository seatRepository;

    public SeatController(RoomRepository roomRepository, SeatRepository seatRepository) {
        this.roomRepository = roomRepository;
        this.seatRepository = seatRepository;
    }

    @GetMapping("/room/{id}")
    public String showSeats(@PathVariable Long id, Model model) {

        Optional<Room> optionalRoom = roomRepository.findById(id);

        if (optionalRoom.isPresent()) {
            Room room = optionalRoom.get();
            List<Seat> seats = room.getSeats();

            model.addAttribute("room", room);
            model.addAttribute("seats", seats);

            return "room/room-seats";
        }

        return "redirect:/cinemes/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {

        Optional<Seat> optionalSeat = seatRepository.findById(id);

        if (optionalSeat.isPresent()) {
            model.addAttribute("seat", optionalSeat.get());
            return "room/edit-room-seats";
        }

        return "redirect:/cinemes/";
    }

    @PostMapping("/edit")
    public String updateSeat(@Valid @ModelAttribute Seat seat, BindingResult result) {

        if (result.hasErrors()) {
            return "room/edit-room-seats";
        }

        seatRepository.save(seat);

        return "redirect:/seats/room/" + seat.getRoom().getId();
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        Optional<Seat> optional = seatRepository.findById(id);
        if (optional.isEmpty()) {
            return "redirect:/room";
        }
        Seat seat = optional.get();
        Room room = seat.getRoom();
        Long roomIdLong = room.getId();

        room.setCapacity(room.getCapacity() - 1);
        roomRepository.save(room);

        seatRepository.delete(seat);
        return "redirect:/seats/room/" + roomIdLong;
    }

    @GetMapping("/create/{roomId}")
    public String showCreateForm(@PathVariable Long roomId, Model model) {
        Optional<Room> optionalRoom = roomRepository.findById(roomId);

        if (optionalRoom.isPresent()) {
            Seat seat = new Seat();
            seat.setRoom(optionalRoom.get());
            model.addAttribute("seat", seat);
            return "room/create-seat";
        }

        return "redirect:/cinemes/";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute Seat seat, BindingResult result) {

        if (result.hasErrors()) {
            return "room/create-seat";
        }

        Optional<Room> optionalRoom = roomRepository.findById(seat.getRoom().getId());
        if (optionalRoom.isPresent()) {
            Room room = optionalRoom.get();
            room.setCapacity(room.getCapacity() + 1);
            roomRepository.save(room);
        }

        seatRepository.save(seat);

        return "redirect:/seats/room/" + seat.getRoom().getId();
    }
}