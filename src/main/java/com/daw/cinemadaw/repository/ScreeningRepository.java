package com.daw.cinemadaw.repository;

import java.time.LocalDateTime; // Importación necesaria
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.daw.cinemadaw.domain.cinema.Movie;
import com.daw.cinemadaw.domain.cinema.Screening;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {
    List<Screening> findByMovieId(Long movieId);
    List<Screening> findByMovie(Movie movie);
    List<Screening> findByScreeningDateTimeGreaterThanEqualOrderByScreeningDateTimeAsc(java.time.LocalDateTime dateTime);
    List<Screening> findByMovieAndScreeningDateTimeGreaterThanEqualOrderByScreeningDateTimeAsc(
        Movie movie, 
        LocalDateTime dateTime
    );
}