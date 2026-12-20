package com.example.cinema.repository;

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
public class JdbcScreeningRepository implements ScreeningRepository {

    private static final String SELECT =
            "SELECT s.id, s.movie_id, m.title AS movie_title, s.start_time, s.price, s.capacity, " +
            "(SELECT COUNT(*) FROM booking_screening bs WHERE bs.screening_id = s.id) AS tickets_sold " +
            "FROM screening s JOIN movie m ON m.id = s.movie_id ";

    private static final RowMapper<Screening> MAPPER = (rs, i) -> {
        Screening s = new Screening();
        s.setId(rs.getLong("id"));
        s.setMovieId(rs.getLong("movie_id"));
        s.setMovieTitle(rs.getString("movie_title"));
        s.setStartTime(rs.getTimestamp("start_time").toLocalDateTime());
        s.setPrice(rs.getBigDecimal("price"));
        s.setCapacity(rs.getInt("capacity"));
        s.setTicketsSold(rs.getInt("tickets_sold"));
        return s;
    };

    private final JdbcTemplate jdbc;

    public JdbcScreeningRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    @Override
    public List<Screening> findAll() {
        return jdbc.query(SELECT + "ORDER BY s.start_time", MAPPER);
    }

    @Override
    public Optional<Screening> findById(long id) {
        return jdbc.query(SELECT + "WHERE s.id = ?", MAPPER, id).stream().findFirst();
    }

    @Override
    public List<Screening> findByBookingId(long bookingId) {
        return jdbc.query(SELECT +
                "JOIN booking_screening b ON b.screening_id = s.id WHERE b.booking_id = ? ORDER BY s.start_time",
                MAPPER, bookingId);
    }

    @Override
    public Screening save(Screening s) {
        if (s.getId() == null) {
            KeyHolder keys = new GeneratedKeyHolder();
            jdbc.update(con -> {
                var ps = con.prepareStatement(
                        "INSERT INTO screening (movie_id, start_time, price, capacity) VALUES (?, ?, ?, ?)",
                        new String[]{"id"});
                ps.setLong(1, s.getMovieId());
                ps.setTimestamp(2, Timestamp.valueOf(s.getStartTime()));
                ps.setBigDecimal(3, s.getPrice());
                ps.setInt(4, s.getCapacity());
                return ps;
            }, keys);
            s.setId(keys.getKey().longValue());
        } else {
            jdbc.update("UPDATE screening SET movie_id = ?, start_time = ?, price = ?, capacity = ? WHERE id = ?",
                    s.getMovieId(), Timestamp.valueOf(s.getStartTime()), s.getPrice(), s.getCapacity(), s.getId());
        }
        return s;
    }

    @Override
    public void deleteById(long id) {
        jdbc.update("DELETE FROM screening WHERE id = ?", id);
    }
}
