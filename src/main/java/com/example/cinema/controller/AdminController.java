package com.example.cinema.controller;

import com.example.cinema.exception.ValidationException;
import com.example.cinema.model.Movie;
import com.example.cinema.model.Screening;
import com.example.cinema.service.BookingService;
import com.example.cinema.service.MovieService;
import com.example.cinema.service.ScreeningService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final MovieService movieService;
    private final ScreeningService screeningService;
    private final BookingService bookingService;

    public AdminController(MovieService movieService, ScreeningService screeningService,
                           BookingService bookingService) {
        this.movieService = movieService;
        this.screeningService = screeningService;
        this.bookingService = bookingService;
    }

    // ---------- movies ----------
    @GetMapping
    public String movies(Model model) {
        fillMovies(model, new Movie());
        return "admin-movies";
    }

    @GetMapping("/movies/{id}/edit")
    public String editMovie(@PathVariable long id, Model model) {
        fillMovies(model, movieService.get(id));
        return "admin-movies";
    }

    @PostMapping("/movies")
    public String createMovie(@ModelAttribute Movie movie) {
        movieService.create(movie);
        return "redirect:/admin";
    }

    @PostMapping("/movies/{id}")
    public String updateMovie(@PathVariable long id, @ModelAttribute Movie movie) {
        movieService.update(id, movie);
        return "redirect:/admin";
    }

    @PostMapping("/movies/{id}/delete")
    public String deleteMovie(@PathVariable long id) {
        movieService.delete(id);
        return "redirect:/admin";
    }

    // ---------- screenings ----------
    @GetMapping("/screenings")
    public String screenings(Model model) {
        fillScreenings(model, new Screening());
        return "admin-screenings";
    }

    @GetMapping("/screenings/{id}/edit")
    public String editScreening(@PathVariable long id, Model model) {
        fillScreenings(model, screeningService.get(id));
        return "admin-screenings";
    }

    @PostMapping("/screenings")
    public String createScreening(@RequestParam Long movieId, @RequestParam String startTime,
                                  @RequestParam BigDecimal price, @RequestParam int capacity) {
        screeningService.create(build(movieId, startTime, price, capacity));
        return "redirect:/admin/screenings";
    }

    @PostMapping("/screenings/{id}")
    public String updateScreening(@PathVariable long id, @RequestParam Long movieId,
                                  @RequestParam String startTime, @RequestParam BigDecimal price,
                                  @RequestParam int capacity) {
        screeningService.update(id, build(movieId, startTime, price, capacity));
        return "redirect:/admin/screenings";
    }

    @PostMapping("/screenings/{id}/delete")
    public String deleteScreening(@PathVariable long id) {
        screeningService.delete(id);
        return "redirect:/admin/screenings";
    }

    // ---------- bookings ----------
    @GetMapping("/bookings")
    public String bookings(Model model) {
        model.addAttribute("bookings", bookingService.findAll());
        return "admin-bookings";
    }

    // ---------- helpers ----------
    private Screening build(Long movieId, String startTime, BigDecimal price, int capacity) {
        Screening s = new Screening();
        s.setMovieId(movieId);
        try {
            s.setStartTime(LocalDateTime.parse(startTime.trim(), FORMAT));
        } catch (DateTimeParseException e) {
            throw new ValidationException("Start time must look like 2027-01-31 18:30");
        }
        s.setPrice(price);
        s.setCapacity(capacity);
        return s;
    }

    private void fillMovies(Model model, Movie form) {
        model.addAttribute("movies", movieService.findAll());
        model.addAttribute("movie", form);
    }

    private void fillScreenings(Model model, Screening form) {
        model.addAttribute("screenings", screeningService.findAll());
        model.addAttribute("movies", movieService.findAll());
        model.addAttribute("screening", form);
    }
}
