package com.example.event.service;

import com.example.event.model.Booking;
import com.example.event.model.User;

import java.util.List;

public interface BookingService {
    Booking createBooking(Booking booking);
    Booking updateBooking(Long bookingId, Booking booking);
    Booking getBookingDetails(Long bookingId);
    void cancelBooking(Long bookingId);
    List<Booking> getBookingsForUser(User user);
    List<Booking> getAllBookings();
}
