package com.klef.fsad.exam;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "movie")
public class Movie {

    @Id
    @Column(name = "movie_id")
    private int id;

    @Column(name = "movie_name", nullable = false, length = 100)
    private String name;

    @Column(name = "release_date", length = 20)
    private String date;

    @Column(name = "status", length = 30)
    private String status;

    @Column(name = "genre", length = 50)
    private String genre;

    @Column(name = "language", length = 50)
    private String language;

    @Column(name = "rating")
    private double rating;

    public Movie() {
    }

    public Movie(int id, String name, String date, String status, String genre, String language, double rating) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.status = status;
        this.genre = genre;
        this.language = language;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", date='" + date + '\'' +
                ", status='" + status + '\'' +
                ", genre='" + genre + '\'' +
                ", language='" + language + '\'' +
                ", rating=" + rating +
                '}';
    }
}
