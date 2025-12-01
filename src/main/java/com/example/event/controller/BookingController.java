package com.example.event.controller;

import com.example.event.model.Booking;
import com.example.event.model.User;
import com.example.event.model.Venue;
import com.example.event.service.BookingService;
import com.example.event.service.VenueService;
import jakarta.servlet.http.HttpSession;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final VenueService venueService;

    public BookingController(BookingService bookingService,
                             VenueService venueService) {
        this.bookingService = bookingService;
        this.venueService = venueService;
    }

    @GetMapping
    public String listBookings(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        if (currentUser.getRole() == User.Role.ADMIN ||
                currentUser.getRole() == User.Role.EVENT_MANAGER) {
            model.addAttribute("bookings", bookingService.getAllBookings());
        } else {
            model.addAttribute("bookings", bookingService.getBookingsForUser(currentUser));
        }
        return "bookings";
    }

    @GetMapping("/create")
    public String showCreateForm(@RequestParam("venueId") Long venueId,
                                 HttpSession session,
                                 Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        Venue venue = venueService.getVenueDetails(venueId);
        Booking booking = new Booking();
        booking.setVenue(venue);
        booking.setCustomer(currentUser);

        model.addAttribute("booking", booking);
        model.addAttribute("eventTypes", Booking.EventType.values());
        return "booking-form";
    }

    @PostMapping("/create")
    public String createBooking(@RequestParam Long venueId,
                                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate eventDate,
                                @RequestParam Booking.EventType eventType,
                                HttpSession session,
                                Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        try {
            Booking booking = new Booking();
            booking.setCustomer(currentUser);
            booking.setVenue(new Venue());
            booking.getVenue().setVenueId(venueId);
            booking.setEventDate(eventDate);
            booking.setEventType(eventType);
            bookingService.createBooking(booking);
            return "redirect:/bookings";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("eventTypes", Booking.EventType.values());
            return "booking-form";
        }
    }

    @PostMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable Long id, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        bookingService.cancelBooking(id);
        return "redirect:/bookings";
    }
}
