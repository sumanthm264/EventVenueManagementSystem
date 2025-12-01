package com.example.event.controller;

import com.example.event.model.Payment;
import com.example.event.model.User;
import com.example.event.model.Booking;
import com.example.event.service.BookingService;
import com.example.event.service.PaymentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;
    private final BookingService bookingService;

    public PaymentController(PaymentService paymentService,
                             BookingService bookingService) {
        this.paymentService = paymentService;
        this.bookingService = bookingService;
    }

    @GetMapping
    public String listPayments(@RequestParam(name = "bookingId", required = false) Long bookingId,
                               HttpSession session,
                               Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        if (bookingId != null) {
            model.addAttribute("payments", paymentService.getPaymentsByBooking(bookingId));
        } else {
            model.addAttribute("payments", null);
        }
        return "payments";
    }

    @PostMapping("/pay")
    public String makePayment(@RequestParam Long bookingId,
                              @RequestParam double amount,
                              HttpSession session,
                              Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        try {
            Booking booking = bookingService.getBookingDetails(bookingId);
            Payment payment = new Payment();
            payment.setBooking(booking);
            payment.setPaymentAmount(BigDecimal.valueOf(amount));
            paymentService.makePayment(payment);
            return "redirect:/payments?bookingId=" + bookingId;
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "payments";
        }
    }
}
