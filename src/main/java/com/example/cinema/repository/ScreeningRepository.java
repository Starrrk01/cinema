package com.example.cinema.repository;

import com.example.cinema.model.Screening;
import java.util.List;
import java.util.Optional;

public interface ScreeningRepository {
    List<Screening> findAll();
    Optional<Screening> findById(long id);
    List<Screening> findByBookingId(long bookingId);
    Screening save(Screening screening);   // insert if id == null, otherwise update
    void deleteById(long id);
}
