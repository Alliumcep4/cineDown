package com.daw.cinemadaw.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.daw.cinemadaw.domain.cinema.Favorite;
import com.daw.cinemadaw.domain.cinema.Movie;
import com.daw.cinemadaw.domain.user.User;
import com.daw.cinemadaw.repository.MovieRepository;
import com.daw.cinemadaw.repository.UserRepository;
import com.daw.cinemadaw.service.FavoriteService;

@Controller
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public FavoriteController(FavoriteService favoriteService,
                              UserRepository userRepository,
                              MovieRepository movieRepository) {
        this.favoriteService = favoriteService;
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }


    @GetMapping("/favorites")
    public String veureFavorits(@AuthenticationPrincipal UserDetails userDetails, Model model) {

        if (userDetails == null) {
            return "redirect:/login";
        }

        Optional<User> userOptional = userRepository.findByUsername(userDetails.getUsername());

        if (userOptional.isEmpty()) {
            return "redirect:/login";
        }

        User user = userOptional.get();

        List<Favorite> favorites = favoriteService.llistarFavorits(user);

        model.addAttribute("favorites", favorites);

        return "client/favorites";
    }


    @PostMapping("/favorites/add/{movieId}")
    public String afegirFavorit(@PathVariable Long movieId,
                                @AuthenticationPrincipal UserDetails userDetails) {

        if (userDetails == null) {
            return "redirect:/login";
        }
        Optional<User> userOptional = userRepository.findByUsername(userDetails.getUsername());
        if (userOptional.isEmpty()) {
            return "redirect:/login";
        }

        Optional<Movie> movieOptional = movieRepository.findById(movieId);
        if (movieOptional.isEmpty()) {
            return "redirect:/client/cartelera";
        }

        User user = userOptional.get();
        Movie movie = movieOptional.get();

        favoriteService.afegirFavorit(user, movie);

        return "redirect:/client/cartelera";
    }


    @PostMapping("/favorites/remove/{movieId}")
    public String eliminarFavorit(@PathVariable Long movieId,
                                  @AuthenticationPrincipal UserDetails userDetails,
                                  String redirectTo) {

        if (userDetails == null) {
            return "redirect:/login";
        }

        Optional<User> userOptional = userRepository.findByUsername(userDetails.getUsername());
        if (userOptional.isEmpty()) {
            return "redirect:/login";
        }

        Optional<Movie> movieOptional = movieRepository.findById(movieId);
        if (movieOptional.isEmpty()) {
            return "redirect:/client/cartelera";
        }

        User user = userOptional.get();
        Movie movie = movieOptional.get();

        favoriteService.eliminarFavorit(user, movie);

        if ("favorites".equals(redirectTo)) {
            return "redirect:/favorites";
        }
        return "redirect:/client/cartelera";
    }
}
