package com.example.event.service;

import com.example.event.model.Payment;

import java.util.List;

public interface PaymentService {
    Payment makePayment(Payment payment);
    Payment getPaymentDetails(Long paymentId);
    List<Payment> getPaymentsByBooking(Long bookingId);
}
