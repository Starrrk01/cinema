package com.example.cinema.service;

import com.example.cinema.exception.NotFoundException;
import com.example.cinema.exception.ValidationException;
import com.example.cinema.model.Screening;
import com.example.cinema.repository.MovieRepository;
import com.example.cinema.repository.ScreeningRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ScreeningService {
    private final ScreeningRepository screenings;
    private final MovieRepository movies;

    public ScreeningService(ScreeningRepository screenings, MovieRepository movies) {
        this.screenings = screenings;
        this.movies = movies;
    }

    public List<Screening> findAll() { return screenings.findAll(); }

    public List<Screening> findUpcoming() {
        LocalDateTime now = LocalDateTime.now();
        return screenings.findAll().stream().filter(s -> s.getStartTime().isAfter(now)).toList();
    }

    public Screening get(long id) {
        return screenings.findById(id).orElseThrow(() -> new NotFoundException("Screening not found: " + id));
    }

    public Screening create(Screening s) {
        s.setId(null);
        validate(s);
        return screenings.save(s);
    }

    public Screening update(long id, Screening s) {
        Screening existing = get(id);
        s.setId(id);
        validate(s);
        if (s.getCapacity() < existing.getTicketsSold())
            throw new ValidationException("Capacity cannot be less than tickets already sold ("
                    + existing.getTicketsSold() + ").");
        return screenings.save(s);
    }

    public void delete(long id) {
        get(id);
        try {
            screenings.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new ValidationException("Cannot delete a screening that already has tickets sold.");
        }
    }

    private void validate(Screening s) {
        if (s.getMovieId() == null || movies.findById(s.getMovieId()).isEmpty())
            throw new ValidationException("Movie does not exist.");
        if (s.getStartTime() == null || !s.getStartTime().isAfter(LocalDateTime.now()))
            throw new ValidationException("Start time must be in the future.");
        if (s.getPrice() == null || s.getPrice().compareTo(BigDecimal.ZERO) <= 0)
            throw new ValidationException("Price must be greater than 0.");
        if (s.getCapacity() <= 0)
            throw new ValidationException("Capacity must be greater than 0.");
    }
}
