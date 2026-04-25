package com.daw.cinemadaw.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.daw.cinemadaw.domain.cinema.Movie;
import com.daw.cinemadaw.repository.CinemaRepository;
import com.daw.cinemadaw.repository.MovieRepository;
import com.daw.cinemadaw.service.NewsService;

@Controller
public class HomeController {

    private final NewsService newsService;
    private final CinemaRepository cinemaRepository;
    private final MovieRepository movieRepository;

    public HomeController(CinemaRepository cinemaRepository, NewsService newsService, MovieRepository movieRepository) {
        this.cinemaRepository = cinemaRepository;
        this.newsService = newsService;
        this.movieRepository = movieRepository;
    }

    @GetMapping("/home")
    public String home(Model model) {
        return "redirect:/"; 
    }


    @GetMapping("/admin")
    public String admin(Model model) {
        List<Movie> movies = movieRepository.findAll();
        model.addAttribute("movies", movies);
        return "admin/home";
    }

    @GetMapping("/client")
    public String client(Model model) {
        return "redirect:/client/cartelera";
    }
}