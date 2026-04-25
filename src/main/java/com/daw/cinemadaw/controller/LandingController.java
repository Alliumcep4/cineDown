package com.daw.cinemadaw.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.daw.cinemadaw.domain.New;
import com.daw.cinemadaw.domain.cinema.Movie;
import com.daw.cinemadaw.repository.MovieRepository;
import com.daw.cinemadaw.service.NewsService;

@Controller
public class LandingController {
    
    private final NewsService newsService;
    private final MovieRepository movieRepository;

    public LandingController(NewsService newsService, MovieRepository movieRepository) {
        this.newsService = newsService;
        this.movieRepository = movieRepository;
    }

    @GetMapping({"/", "/landing"})
    public String landing(Model model) {
        List<New> llista = new ArrayList<>();
        try {
            llista = newsService.getNews();
        } catch (Exception e) {
            System.err.println("Error al llegir noticies");        
        }
        model.addAttribute("llista", llista);
        
        List<Movie> movies = movieRepository.findAll();
        model.addAttribute("movies", movies);
        
        return "landing"; 
    }

    @GetMapping("/login")
    public String login() {
        return "login"; 
    }
    
}