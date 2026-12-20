package com.example.cinema.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Booking {
    private Long id;
    private String customerName;
    private LocalDateTime createdAt;
    private List<Screening> screenings = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<Screening> getScreenings() { return Collections.unmodifiableList(screenings); }
    public void setScreenings(List<Screening> screenings) { this.screenings = new ArrayList<>(screenings); }

    public BigDecimal getTotal() {
        return screenings.stream().map(Screening::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Booking b)) return false;
        return Objects.equals(id, b.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "Booking{id=" + id + ", customer='" + customerName + "', tickets=" + screenings.size() + "}";
    }
}
