package com.example.event.service.impl;

import com.example.event.model.Booking;
import com.example.event.model.Payment;
import com.example.event.repository.BookingRepository;
import com.example.event.repository.PaymentRepository;
import com.example.event.service.PaymentService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository,
                              BookingRepository bookingRepository) {
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public Payment makePayment(Payment payment) {
        if (payment.getBooking() == null || payment.getBooking().getBookingId() == null) {
            throw new RuntimeException("Booking is required");
        }
        Booking booking = bookingRepository.findById(payment.getBooking().getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        payment.setBooking(booking);
        payment.setPaymentDate(LocalDate.now());
        if (payment.getPaymentAmount() == null ||
                payment.getPaymentAmount().doubleValue() <= 0) {
            payment.setPaymentStatus(Payment.Status.FAILED);
        } else {
            payment.setPaymentStatus(Payment.Status.SUCCESS);
        }
        return paymentRepository.save(payment);
    }

    @Override
    public Payment getPaymentDetails(Long paymentId) {
        return paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    @Override
    public List<Payment> getPaymentsByBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        return paymentRepository.findByBooking(booking);
    }
}
