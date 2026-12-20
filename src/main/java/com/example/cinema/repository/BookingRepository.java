package com.example.cinema.repository;

import com.example.cinema.model.Booking;
import java.util.List;
import java.util.Optional;

public interface BookingRepository {
    List<Booking> findAll();              // bookings without screenings loaded
    Optional<Booking> findById(long id);  // booking without screenings loaded
    Booking save(Booking booking);        // saves booking + links in booking_screening
}
