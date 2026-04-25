package com.daw.cinemadaw.domain.cinema;

import com.daw.cinemadaw.domain.user.User;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

// Entitat JPA que representa una pel·lícula marcada com a favorita per un usuari
@Entity
public class Favorite {

    // Clau primària autogenerada
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relació amb l'usuari: un usuari pot tenir molts favorits
    @ManyToOne
    private User user;

    // Relació amb la pel·lícula: una pel·lícula pot ser favorita de molts usuaris
    @ManyToOne
    private Movie movie;

    // Constructor buit obligatori per JPA
    public Favorite() {
    }

    // Getters i Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }
}
