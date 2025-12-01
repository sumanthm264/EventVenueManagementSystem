package com.example.event.service;

import com.example.event.model.Booking;
import com.example.event.model.Payment;
import com.example.event.repository.BookingRepository;
import com.example.event.repository.PaymentRepository;
import com.example.event.service.impl.PaymentServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    @Test
    void makePayment_withNegativeAmount_setsFailed() {
        Payment p = new Payment();
        Booking b = new Booking();
        b.setBookingId(1L);
        p.setBooking(b);
        p.setPaymentAmount(BigDecimal.valueOf(-10));

        when(bookingRepository.findById(1L)).thenReturn(Optional.of(b));
        when(paymentRepository.save(any(Payment.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        Payment saved = paymentService.makePayment(p);
        assertEquals(Payment.Status.FAILED, saved.getPaymentStatus());
    }

    @Test
    void makePayment_success_setsStatusSuccess() {
        Payment p = new Payment();
        Booking b = new Booking();
        b.setBookingId(1L);
        p.setBooking(b);
        p.setPaymentAmount(BigDecimal.valueOf(100));

        when(bookingRepository.findById(1L)).thenReturn(Optional.of(b));
        when(paymentRepository.save(any(Payment.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        Payment saved = paymentService.makePayment(p);
        assertEquals(Payment.Status.SUCCESS, saved.getPaymentStatus());
    }
}
