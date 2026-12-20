package com.example.cinema.repository;

import com.example.cinema.model.Booking;
import com.example.cinema.model.Screening;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcBookingRepository implements BookingRepository {

    private static final RowMapper<Booking> MAPPER = (rs, i) -> {
        Booking b = new Booking();
        b.setId(rs.getLong("id"));
        b.setCustomerName(rs.getString("customer_name"));
        b.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return b;
    };

    private final JdbcTemplate jdbc;

    public JdbcBookingRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    @Override
    public List<Booking> findAll() {
        return jdbc.query("SELECT id, customer_name, created_at FROM booking ORDER BY id DESC", MAPPER);
    }

    @Override
    public Optional<Booking> findById(long id) {
        return jdbc.query("SELECT id, customer_name, created_at FROM booking WHERE id = ?", MAPPER, id)
                .stream().findFirst();
    }

    @Override
    public Booking save(Booking booking) {
        KeyHolder keys = new GeneratedKeyHolder();
        jdbc.update(con -> {
            var ps = con.prepareStatement(
                    "INSERT INTO booking (customer_name, created_at) VALUES (?, ?)", new String[]{"id"});
            ps.setString(1, booking.getCustomerName());
            ps.setTimestamp(2, Timestamp.valueOf(booking.getCreatedAt()));
            return ps;
        }, keys);
        booking.setId(keys.getKey().longValue());

        for (Screening s : booking.getScreenings()) {
            jdbc.update("INSERT INTO booking_screening (booking_id, screening_id) VALUES (?, ?)",
                    booking.getId(), s.getId());
        }
        return booking;
    }
}
