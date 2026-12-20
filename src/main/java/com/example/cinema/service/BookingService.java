package com.example.cinema.service;

import com.example.cinema.exception.NotFoundException;
import com.example.cinema.exception.ValidationException;
import com.example.cinema.model.Booking;
import com.example.cinema.model.Screening;
import com.example.cinema.repository.BookingRepository;
import com.example.cinema.repository.ScreeningRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookings;
    private final ScreeningRepository screenings;

    public BookingService(BookingRepository bookings, ScreeningRepository screenings) {
        this.bookings = bookings;
        this.screenings = screenings;
    }

    /** One ticket per selected screening. */
    public Booking book(String customerName, List<Long> screeningIds) {
        if (customerName == null || customerName.isBlank())
            throw new ValidationException("Your name must not be empty.");
        if (screeningIds == null || screeningIds.isEmpty())
            throw new ValidationException("Select at least one screening.");

        List<Screening> selected = new ArrayList<>();
        for (Long id : new LinkedHashSet<>(screeningIds)) {
            Screening s = screenings.findById(id)
                    .orElseThrow(() -> new NotFoundException("Screening not found: " + id));
            if (!s.getStartTime().isAfter(LocalDateTime.now()))
                throw new ValidationException("Screening of '" + s.getMovieTitle() + "' has already started.");
            if (s.getSeatsLeft() <= 0)
                throw new ValidationException("Screening of '" + s.getMovieTitle() + "' is sold out.");
            selected.add(s);
        }

        Booking booking = new Booking();
        booking.setCustomerName(customerName.trim());
        booking.setCreatedAt(LocalDateTime.now());
        booking.setScreenings(selected);
        return bookings.save(booking);
    }

    public Booking get(long id) {
        Booking b = bookings.findById(id).orElseThrow(() -> new NotFoundException("Booking not found: " + id));
        b.setScreenings(screenings.findByBookingId(id));
        return b;
    }

    public List<Booking> findAll() {
        List<Booking> all = bookings.findAll();
        all.forEach(b -> b.setScreenings(screenings.findByBookingId(b.getId())));
        return all;
    }
}
