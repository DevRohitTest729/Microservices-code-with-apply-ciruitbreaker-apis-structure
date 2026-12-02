package com.movie.ticket.booking.system.service.impl;

import com.movie.ticket.booking.system.constants.LoggerConstants;
import com.movie.ticket.booking.system.dtos.BookingDTO;
import com.movie.ticket.booking.system.dtos.BookingStatus;
import com.movie.ticket.booking.system.entities.PaymentEntity;
import com.movie.ticket.booking.system.enums.PaymentStatus;
import com.movie.ticket.booking.system.kafka.publisher.PaymentServiceKafkaPublisher;
import com.movie.ticket.booking.system.repositories.PaymentRespository;
import com.movie.ticket.booking.system.service.PaymentService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
public class PaymentServiceIMPL implements PaymentService {

    @Autowired
    private PaymentRespository paymentRespository;

    @Autowired
    private StripePaymentGateway stripePaymentGateway;

    @Autowired
    private PaymentServiceKafkaPublisher paymentServiceKafkaPublisher;

    @Override
    @Transactional
    public BookingDTO createPayment(BookingDTO bookingDTO) {

        log.info(LoggerConstants.ENTERED_SERVICE_MESSAGE.getValue(), "create payment", this.getClass(), bookingDTO.toString());

        PaymentEntity paymentEntity = PaymentEntity.builder()
                .paymentStatus(PaymentStatus.PENDING)
                .paymentAmount(bookingDTO.getBookingAmt())
                .bookingId(bookingDTO.getUserId())
                .paymenDateTime(LocalDateTime.now())
                .build();

        PaymentEntity paymentEntitySaved = this.paymentRespository.save(paymentEntity);
        // make call to strip payment service
        this.stripePaymentGateway.makePayment(bookingDTO);
        if (bookingDTO.getBookingStatus().equals(BookingStatus.CONFIRMED)) {
            paymentEntitySaved.setPaymentStatus(PaymentStatus.CONFIRMED);
//            bookingDTO.setBookingStatus(BookingStatus.CONFIRMED);
        } else {
            paymentEntitySaved.setPaymentStatus(PaymentStatus.FAILED);
            bookingDTO.setBookingStatus(BookingStatus.CANCELLED);
        }
        return bookingDTO;

    }

    @Override
    @Transactional
    public void processPayment(BookingDTO bookingDTO) {

        log.info("received booking detail in pyamnet service with Data::{}", bookingDTO.toString());
        PaymentEntity paymentEntity = PaymentEntity.builder()
                .paymentStatus(PaymentStatus.PENDING)
                .paymentAmount(bookingDTO.getBookingAmt())
                .bookingId(bookingDTO.getUserId())
                .paymenDateTime(LocalDateTime.now())
                .build();
        PaymentEntity paymentEntitySaved = this.paymentRespository.save(paymentEntity);

        this.stripePaymentGateway.makePayment(bookingDTO);

        if (bookingDTO.getBookingStatus().equals(BookingStatus.CONFIRMED)) {
            paymentEntitySaved.setPaymentStatus(PaymentStatus.CONFIRMED);
//            bookingDTO.setBookingStatus(BookingStatus.CONFIRMED);
        } else {
            paymentEntitySaved.setPaymentStatus(PaymentStatus.FAILED);
            bookingDTO.setBookingStatus(BookingStatus.CANCELLED);
        }

        this.paymentServiceKafkaPublisher.pushDataToPaymentResponseTopic(bookingDTO);

//        return bookingDTO;
    }
}
