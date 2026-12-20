package com.example.cinema.repository;

import com.example.cinema.model.Movie;
import java.util.List;
import java.util.Optional;

public interface MovieRepository {
    List<Movie> findAll();
    Optional<Movie> findById(long id);
    Movie save(Movie movie);       // insert if id == null, otherwise update
    void deleteById(long id);
}
