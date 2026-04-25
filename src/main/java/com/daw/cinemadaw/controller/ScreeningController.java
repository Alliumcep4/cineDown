package com.daw.cinemadaw.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.daw.cinemadaw.domain.cinema.Favorite;
import com.daw.cinemadaw.domain.cinema.Movie;
import com.daw.cinemadaw.domain.cinema.Screening;
import com.daw.cinemadaw.domain.user.User;
import com.daw.cinemadaw.repository.MovieRepository;
import com.daw.cinemadaw.repository.RoomRepository;
import com.daw.cinemadaw.repository.ScreeningRepository;
import com.daw.cinemadaw.repository.UserRepository;
import com.daw.cinemadaw.service.FavoriteService;

import jakarta.validation.Valid;

@Controller
public class ScreeningController {

    private final MovieRepository movieRepository;
    private final ScreeningRepository screeningRepository;
    private final RoomRepository roomRepository;
    private final FavoriteService favoriteService;
    private final UserRepository userRepository;

    public ScreeningController(ScreeningRepository screeningRepository, MovieRepository movieRepository,
            RoomRepository roomRepository, FavoriteService favoriteService, UserRepository userRepository) {
        this.movieRepository = movieRepository;
        this.screeningRepository = screeningRepository;
        this.roomRepository = roomRepository;
        this.favoriteService = favoriteService;
        this.userRepository = userRepository;
    }

    @GetMapping("/client/cartelera")
    public String carteleraCliente(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        List<Movie> moviesInCartelera = movieRepository.findAll();
        model.addAttribute("movies", moviesInCartelera);

        if (userDetails != null) {
            Optional<User> userOptional = userRepository.findByUsername(userDetails.getUsername());
            if (userOptional.isPresent()) {
                List<Favorite> favorites = favoriteService.llistarFavorits(userOptional.get());

                List<Long> favoriteMovieIds = new ArrayList<>();
                for (Favorite fav : favorites) {
                    favoriteMovieIds.add(fav.getMovie().getId());
                }

                model.addAttribute("favoriteMovieIds", favoriteMovieIds);
            }
        }

        return "client/home";
    }


    @GetMapping("/movie/{movieId}/screening")
    public String screening(@PathVariable Long movieId, Model model) {
        Optional<Movie> optionalMovie = movieRepository.findById(movieId);
        if (optionalMovie.isEmpty()) return "redirect:/movie";
        
        Movie movie = optionalMovie.get();
        model.addAttribute("movie", movie);
        model.addAttribute("list", screeningRepository.findByMovie(movie));
        
        return "movie/screening";
    }

    @GetMapping("/movie/{movieId}/screening/create")
    public String showCreateForm(@PathVariable Long movieId, Model model) {
        Optional<Movie> optionalMovie = movieRepository.findById(movieId);
        if (optionalMovie.isEmpty()) return "redirect:/movie";

        Screening screening = new Screening();
        screening.setMovie(optionalMovie.get());
        
        model.addAttribute("screening", screening);
        model.addAttribute("rooms", roomRepository.findAll());
        return "movie/create-screening";
    }

    @PostMapping("/movie/{movieId}/screening/create")
    public String createScreening(@PathVariable Long movieId, @Valid @ModelAttribute Screening screening, BindingResult result, Model model) {
        Optional<Movie> optionalMovie = movieRepository.findById(movieId);
        
        if (result.hasErrors() || optionalMovie.isEmpty()) {
            model.addAttribute("rooms", roomRepository.findAll());
            optionalMovie.ifPresent(screening::setMovie);
            return "movie/create-screening";
        }

        screening.setMovie(optionalMovie.get());
        screeningRepository.save(screening);
        return "redirect:/movie/" + movieId + "/screening";
    }

    @GetMapping("/movie/{movieId}/screening/edit/{id}")
    public String showEditForm(@PathVariable Long movieId, @PathVariable Long id, Model model) {
        Optional<Screening> optional = screeningRepository.findById(id);
        if (optional.isPresent()) {
            model.addAttribute("screening", optional.get());
            model.addAttribute("rooms", roomRepository.findAll());
            return "movie/edit-screening";
        }
        return "redirect:/movie/" + movieId + "/screening";
    }

    @PostMapping("/movie/{movieId}/screening/edit")
    public String editScreening(@PathVariable Long movieId, @Valid @ModelAttribute Screening screening, BindingResult result, Model model) {
        Optional<Movie> optionalMovie = movieRepository.findById(movieId);

        if (result.hasErrors() || optionalMovie.isEmpty()) {
            model.addAttribute("rooms", roomRepository.findAll());
            optionalMovie.ifPresent(screening::setMovie); 
            return "movie/edit-screening";
        }

        screening.setMovie(optionalMovie.get());
        screeningRepository.save(screening);
        
        return "redirect:/movie/" + movieId + "/screening";
    }

    @GetMapping("/movie/{movieId}/screening/delete/{id}")
    public String delete(@PathVariable Long movieId, @PathVariable Long id) {
        if (screeningRepository.existsById(id)) {
            screeningRepository.deleteById(id);
        }
        return "redirect:/movie/" + movieId + "/screening";
    }

    @GetMapping("/client/movie/{movieId}/screenings")
    public String clientMovieScreenings(@PathVariable Long movieId, Model model) {
        Optional<Movie> optionalMovie = movieRepository.findById(movieId);
        if (optionalMovie.isEmpty()) return "redirect:/client/cartelera";
        
        Movie movie = optionalMovie.get();
        model.addAttribute("movie", movie);
        model.addAttribute("list", screeningRepository.findByMovieAndScreeningDateTimeGreaterThanEqualOrderByScreeningDateTimeAsc(movie, java.time.LocalDateTime.now()));
        
        return "client/movie-screenings";
    }
}