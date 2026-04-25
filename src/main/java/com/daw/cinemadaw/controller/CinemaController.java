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

import com.daw.cinemadaw.domain.cinema.Cinema;
import com.daw.cinemadaw.dto.ServicesListDTO;
import com.daw.cinemadaw.repository.CinemaRepository;

import jakarta.validation.Valid;
    
@Controller
public class CinemaController {

    private final CinemaRepository cinemaRepository; 

    public CinemaController(CinemaRepository cinemaRepository) {
        this.cinemaRepository = cinemaRepository;
    }

    @GetMapping("/cinemes")
    public String cinemes(Model model) {
        List<Cinema> cinemes = cinemaRepository.findAll();
        model.addAttribute("llista", cinemes);
        return "cinemes"; 
    }

    @GetMapping("/cinema/{id}")
    public String detall(@PathVariable Long id, Model model) {
        Optional<Cinema> optional = cinemaRepository.findById(id);
        if (optional.isPresent()) {
            model.addAttribute("cinema", optional.get());
            return "detall-cinema"; 
        }
        return "redirect:/cinemes";
    }

    @GetMapping("/cinema/delete/{id}")
    public String delete(@PathVariable Long id) {

        if (cinemaRepository.existsById(id)) {
            cinemaRepository.deleteById(id);
        }
        return "redirect:/cinemes";
    }

    @GetMapping("/cinema/create")
    public String mostrarFormulariAlta(Model model) {
        model.addAttribute("cinema", new Cinema());
        return "create-cinema"; 
    }

    @PostMapping("/cinema/create")
    public String altaCinema(@Valid @ModelAttribute Cinema cinema, BindingResult result) {
        if (result.hasErrors()) {
            return "create-cinema"; 
        }
        cinemaRepository.save(cinema);
        return "redirect:/cinemes";
    }

    @GetMapping("/cinema/edit/{id}")
    public String mostrarFormulariEditar(@PathVariable Long id, Model model) {
        Optional<Cinema> optional = cinemaRepository.findById(id);
        if (optional.isPresent()) {
            model.addAttribute("cinema", optional.get());
            return "edit-cinema"; 
        }
        return "redirect:/cinemes";
    }

    @PostMapping("/cinema/edit")
    public String editarCinema(@Valid @ModelAttribute Cinema cinema, BindingResult result) {
        if (result.hasErrors()) {
            return "edit-cinema";
        }
        Optional<Cinema> optional = cinemaRepository.findById(cinema.getId());
        if (optional.isEmpty()) {
            return "redirect:/cinemes";
        }

        Cinema existent = optional.get();
        existent.setName(cinema.getName());
        existent.setAddress(cinema.getAddress());
        existent.setCity(cinema.getCity());
        existent.setPostalCode(cinema.getPostalCode());

        cinemaRepository.save(existent);
        return "redirect:/cinemes";
    }

    @GetMapping("/cinema/services")
public String showForm(Model model) {

    model.addAttribute("servicesDTO", new ServicesListDTO());

    model.addAttribute("allServices", List.of(
        "crispetes",
        "parking",
        "begudes",
        "vip",
        "imax"
    ));

    return "cinemas/services-form";
}

@PostMapping("/services")
public String save(@ModelAttribute ServicesListDTO dto) {

    System.out.println(dto.getServices());

    return "redirect:/"; 
}

}