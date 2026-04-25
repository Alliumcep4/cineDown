package com.daw.cinemadaw.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.daw.cinemadaw.domain.cinema.Favorite;
import com.daw.cinemadaw.domain.cinema.Movie;
import com.daw.cinemadaw.domain.user.User;
import com.daw.cinemadaw.repository.FavoriteRepository;

@Service
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;

    public FavoriteService(FavoriteRepository favoriteRepository) {
        this.favoriteRepository = favoriteRepository;
    }

    public void afegirFavorit(User user, Movie movie) {
        boolean jaExisteix = favoriteRepository.existsByUserAndMovie(user, movie);

        if (jaExisteix) {
            return;
        }

        Favorite favorit = new Favorite();
        favorit.setUser(user);
        favorit.setMovie(movie);
        favoriteRepository.save(favorit);
    }

    public void eliminarFavorit(User user, Movie movie) {
        Optional<Favorite> favorit = favoriteRepository.findByUserAndMovie(user, movie);

        if (favorit.isPresent()) {
            favoriteRepository.delete(favorit.get());
        }
    }

    public List<Favorite> llistarFavorits(User user) {
        return favoriteRepository.findByUser(user);
    }

    public boolean esFavorit(User user, Movie movie) {
        return favoriteRepository.existsByUserAndMovie(user, movie);
    }
}
