package com.daw.cinemadaw.domain.cinema;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Títol obligatori")
    @Size(min = 5, max = 500, message = "El títol ha de tenir entre 5 i 500 caràcters")
    @Column(nullable = false, length = 500)
    private String title;

    @NotNull(message = "Duració obligatòria")
    @Min(value = 1, message = "La duració ha de ser positiva")
    @Column(name = "duration_minutes", nullable = false)
    private Integer duration;

    @NotBlank(message = "Gènere obligatori")
    @Size(min = 3, max = 50, message = "El gènere ha de tenir entre 3 i 50 caràcters")
    @Column(length = 50)
    private String genre;

    @NotBlank(message = "Descripció obligatòria")
    @Column(columnDefinition = "TEXT")
    private String description;

    @NotNull(message = "Data obligatòria")
    @Column(name = "date", nullable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    @Column(name = "image_url")
    private String imageUrl;

    @ManyToOne
    private Cinema cinema;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Screening> screenings;

    public Movie() {
    }

    public Movie(Long id, String title, Integer duration, String genre, String description, LocalDate date,
            Cinema cinema, String imageUrl) {
        this.id = id;
        this.title = title;
        this.duration = duration;
        this.genre = genre;
        this.description = description;
        this.date = date;
        this.cinema = cinema;
        this.imageUrl = imageUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Cinema getCinema() {
        return cinema;
    }

    public void setCinema(Cinema cinema) {
        this.cinema = cinema;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }

    @Override
    public String toString() {
        return "Movie [id=" + id + ", title=" + title + ", duration=" + duration + ", genre=" + genre + ", description="
                + description + ", date=" + date + ", cinema=" + cinema + ", imageUrl=" + imageUrl + "]";
    }

}
