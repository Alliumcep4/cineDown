package com.daw.cinemadaw.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.daw.cinemadaw.domain.cinema.Cinema;
import com.daw.cinemadaw.domain.cinema.Room;
import com.daw.cinemadaw.domain.cinema.Seat;
import com.daw.cinemadaw.repository.CinemaRepository;
import com.daw.cinemadaw.repository.RoomRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/room")
public class RoomController {

    private final RoomRepository roomRepository;
    private final CinemaRepository cinemaRepository;

    public RoomController(RoomRepository roomRepository, CinemaRepository cinemaRepository) {
        this.roomRepository = roomRepository;
        this.cinemaRepository = cinemaRepository;
    }

    @GetMapping("")
    public String room(Model model) {
        model.addAttribute("list", roomRepository.findAll());
        return "room/room";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Optional<Room> optional = roomRepository.findById(id);
        if (optional.isEmpty()) {
            return "redirect:/room";
        }
        Room room = optional.get();
        if (room.getSeats() != null) {
            room.setCapacity(room.getSeats().size());
            roomRepository.save(room);
        }
        model.addAttribute("room", room);
        return "room/detail-room";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        Optional<Room> optional = roomRepository.findById(id);
        if (optional.isEmpty()) {

            return "redirect:/cinema";
        }
        Room room = optional.get();
        Long cinemaId = room.getCinema().getId();
        roomRepository.delete(room);
        return "redirect:/cinema/" + cinemaId;
    }

   @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Room> optional = roomRepository.findById(id);
        if (optional.isEmpty()) {
            return "redirect:/cinema/";
        }
        model.addAttribute("room", optional.get());
        return "room/edit-room";
    }

    @PostMapping("/edit")
    public String editRoom(@Valid @ModelAttribute Room room, BindingResult result) {
        if (result.hasErrors()) {
            return "room/edit-room";
        }

        Optional<Room> existingRoom = roomRepository.findById(room.getId());
        if (existingRoom.isEmpty()) {
            return "redirect:/cinema/";
        }

        Room roomToUpdate = existingRoom.get();
        int oldCapacity = roomToUpdate.getSeats().size();
        int newCapacity = room.getCapacity();

        roomToUpdate.setName(room.getName());
        roomToUpdate.setCapacity(newCapacity);

        while (roomToUpdate.getSeats().size() < newCapacity) {
            int total = roomToUpdate.getSeats().size();
            
            Seat s = new Seat();
            s.setX(total);
            s.setY(total);
            s.setNumber(total + 1);
            s.setSeatRow("Fila " + (total + 1));
            s.setRoom(roomToUpdate);
            
            roomToUpdate.getSeats().add(s);
        }
        
        while (roomToUpdate.getSeats().size() > newCapacity) {
            int ultimo = roomToUpdate.getSeats().size() - 1;
            roomToUpdate.getSeats().remove(ultimo);
        }

        roomRepository.save(roomToUpdate);
        
        return "redirect:/cinema/" + roomToUpdate.getCinema().getId();
    }

    @GetMapping("/create/{cinemaId}")
    public String createRoom (@PathVariable Long cinemaId, Model model) {
        Room room = new Room();
        model.addAttribute("room", room);
        model.addAttribute("cinemaId", cinemaId);
        return "room/create-room";
    }

    @PostMapping("/create/{cinemaId}")
    public String create (@PathVariable Long cinemaId, @Valid @ModelAttribute Room room, BindingResult result) {
        if (result.hasErrors()) {
            return "/room/create-room"; 
        }
        Optional cinemaOptional = cinemaRepository.findById(cinemaId);
        if (cinemaOptional.isEmpty()) {
            return "redirect:/cinema/"; 
        }
        Cinema cinema = (Cinema) cinemaOptional.get(); 
        room.setCinema(cinema);
        
        int capacity = room.getCapacity();
        for(int i = 0; i < capacity; i++) {
            Seat s = new Seat();
            s.setX(i);
            s.setY(i);
            s.setNumber(i + 1);
            s.setSeatRow("Fila " + (i + 1));
            s.setRoom(room);
            room.getSeats().add(s);
        }

        roomRepository.save(room);
        return "redirect:/cinema/"+cinemaId;
    }

}
