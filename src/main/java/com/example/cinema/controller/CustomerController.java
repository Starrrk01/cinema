package com.example.cinema.controller;

import com.example.cinema.model.Booking;
import com.example.cinema.service.BookingService;
import com.example.cinema.service.ScreeningService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CustomerController {
    private final ScreeningService screeningService;
    private final BookingService bookingService;

    public CustomerController(ScreeningService screeningService, BookingService bookingService) {
        this.screeningService = screeningService;
        this.bookingService = bookingService;
    }

    @GetMapping("/")
    public String schedule(Model model) {
        model.addAttribute("screenings", screeningService.findUpcoming());
        return "index";
    }

    @PostMapping("/booking")
    public String book(@RequestParam String customerName,
                       @RequestParam(required = false) List<Long> screeningIds) {
        Booking booking = bookingService.book(customerName, screeningIds);
        return "redirect:/booking/" + booking.getId();
    }

    @GetMapping("/booking/{id}")
    public String details(@PathVariable long id, Model model) {
        model.addAttribute("booking", bookingService.get(id));
        return "booking";
    }
}
