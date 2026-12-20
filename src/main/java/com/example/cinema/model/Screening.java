package com.example.cinema.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Screening {
    private Long id;
    private Long movieId;
    private String movieTitle;     // filled from JOIN
    private LocalDateTime startTime;
    private BigDecimal price;
    private int capacity;
    private int ticketsSold;       // filled from subquery

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getMovieId() { return movieId; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }
    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getTicketsSold() { return ticketsSold; }
    public void setTicketsSold(int ticketsSold) { this.ticketsSold = ticketsSold; }

    public int getSeatsLeft() { return capacity - ticketsSold; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Screening s)) return false;
        return Objects.equals(id, s.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "Screening{id=" + id + ", movie='" + movieTitle + "', start=" + startTime + ", price=" + price + "}";
    }
}
