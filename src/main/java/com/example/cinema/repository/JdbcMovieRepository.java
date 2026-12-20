package com.example.cinema.repository;

import com.example.cinema.model.Movie;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcMovieRepository implements MovieRepository {

    private static final RowMapper<Movie> MAPPER = (rs, i) -> {
        Movie m = new Movie();
        m.setId(rs.getLong("id"));
        m.setTitle(rs.getString("title"));
        m.setGenre(rs.getString("genre"));
        m.setDurationMin(rs.getInt("duration_min"));
        return m;
    };

    private final JdbcTemplate jdbc;

    public JdbcMovieRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    @Override
    public List<Movie> findAll() {
        return jdbc.query("SELECT id, title, genre, duration_min FROM movie ORDER BY id", MAPPER);
    }

    @Override
    public Optional<Movie> findById(long id) {
        return jdbc.query("SELECT id, title, genre, duration_min FROM movie WHERE id = ?", MAPPER, id)
                .stream().findFirst();
    }

    @Override
    public Movie save(Movie movie) {
        if (movie.getId() == null) {
            KeyHolder keys = new GeneratedKeyHolder();
            jdbc.update(con -> {
                var ps = con.prepareStatement(
                        "INSERT INTO movie (title, genre, duration_min) VALUES (?, ?, ?)", new String[]{"id"});
                ps.setString(1, movie.getTitle());
                ps.setString(2, movie.getGenre());
                ps.setInt(3, movie.getDurationMin());
                return ps;
            }, keys);
            movie.setId(keys.getKey().longValue());
        } else {
            jdbc.update("UPDATE movie SET title = ?, genre = ?, duration_min = ? WHERE id = ?",
                    movie.getTitle(), movie.getGenre(), movie.getDurationMin(), movie.getId());
        }
        return movie;
    }

    @Override
    public void deleteById(long id) {
        jdbc.update("DELETE FROM movie WHERE id = ?", id);
    }
}
