package com.daw.cinemadaw.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.daw.cinemadaw.domain.cinema.Movie;
import com.daw.cinemadaw.repository.CinemaRepository;
import com.daw.cinemadaw.repository.MovieRepository;

import jakarta.validation.Valid;

@Controller
public class MovieController {
    
    private final MovieRepository movieRepository;
    private final CinemaRepository cinemaRepository;

    public MovieController(MovieRepository movieRepository, CinemaRepository cinemaRepository) {
        this.movieRepository = movieRepository;
        this.cinemaRepository = cinemaRepository;
    }

    @GetMapping("/movie")
    public String movie(Model model) {
        model.addAttribute("list", movieRepository.findAll());
        return "movie/movie";
    }

    @GetMapping("/movie/create")
    public String showCreateForm(Model model) {
        model.addAttribute("movie", new Movie());
        return "movie/create-movie";
    }

    @PostMapping("/movie/create")
    public String createMovie(@Valid @ModelAttribute Movie movie, BindingResult result) {
        if (result.hasErrors()) {
            return "movie/create-movie";
        }
        movieRepository.save(movie);
        return "redirect:/movie";
    }

    @GetMapping("/movie/delete/{id}")
    public String delete(@PathVariable Long id) {
        Optional<Movie> optional = movieRepository.findById(id);
        if (optional.isPresent()) {
            Movie movie = optional.get();
            movieRepository.delete(movie);
        }
        return "redirect:/movie";
    }

    @GetMapping("/movie/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Movie> optional = movieRepository.findById(id);
        if (optional.isPresent()) {
            Movie movie = optional.get();
            model.addAttribute("movie", movie);
            return "movie/edit-movie";
        }
        return "redirect:/movie";
    }
@PostMapping("/movie/edit")
    
    public String editMovie(@Valid @ModelAttribute Movie movie, BindingResult result) {
        if (result.hasErrors()) {
            return "movie/edit-movie";
        }
        movieRepository.save(movie);
        return "redirect:/movie";
    }

    @GetMapping("/movie/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Optional<Movie> optional = movieRepository.findById(id);
        if (optional.isPresent()) {
            Movie movie = optional.get();
            model.addAttribute("movie", movie);
            return "movie/detail-movie";
        }
        return "redirect:/movie";
    }
}