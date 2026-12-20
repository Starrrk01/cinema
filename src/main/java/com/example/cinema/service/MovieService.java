package com.example.cinema.service;

import com.example.cinema.exception.NotFoundException;
import com.example.cinema.exception.ValidationException;
import com.example.cinema.model.Movie;
import com.example.cinema.repository.MovieRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    private final MovieRepository movies;

    public MovieService(MovieRepository movies) { this.movies = movies; }

    public List<Movie> findAll() { return movies.findAll(); }

    public Movie get(long id) {
        return movies.findById(id).orElseThrow(() -> new NotFoundException("Movie not found: " + id));
    }

    public Movie create(Movie movie) {
        movie.setId(null);
        validate(movie);
        return movies.save(movie);
    }

    public Movie update(long id, Movie movie) {
        get(id);
        movie.setId(id);
        validate(movie);
        return movies.save(movie);
    }

    public void delete(long id) {
        get(id);
        try {
            movies.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new ValidationException("Cannot delete a movie that has screenings. Delete its screenings first.");
        }
    }

    private void validate(Movie m) {
        if (m.getTitle() == null || m.getTitle().isBlank())
            throw new ValidationException("Title must not be empty.");
        if (m.getGenre() == null || m.getGenre().isBlank())
            throw new ValidationException("Genre must not be empty.");
        if (m.getDurationMin() <= 0)
            throw new ValidationException("Duration must be greater than 0.");
    }
}
