package com.movie.ticket.booking.system.services.impl;

import com.movie.ticket.booking.system.broker.PaymentServiceBroker;
import com.movie.ticket.booking.system.dtos.BookingDTO;
import com.movie.ticket.booking.system.dtos.BookingStatus;
import com.movie.ticket.booking.system.entity.BookingEntity;

import com.movie.ticket.booking.system.kafka.publisher.BookingServiceKafkaPublisher;
import com.movie.ticket.booking.system.repositories.BookingRespository;
import com.movie.ticket.booking.system.services.BookingService;
import com.movie.ticket.booking.system.utils.mapper.BookingMapper;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class BookingServiceIMPL implements BookingService {

    @Autowired
    private BookingRespository respository;

    @Autowired
    private PaymentServiceBroker paymentServiceBroker;

    @Autowired
    private BookingServiceKafkaPublisher bookingServiceKafkaPublisher;

    @Autowired
    private BookingMapper bookingMapper;
    private String message;

    @Override
    @Transactional
    public BookingDTO createBooking(BookingDTO bookingDTO) {
        BookingEntity bookingEntity = null;

        bookingEntity = bookingMapper.toBookingEntity(bookingDTO);
        bookingEntity.setBookingStatus(BookingStatus.PENDING);

        BookingEntity bookingEntitySaved = respository.save(bookingEntity);
        // call paymnet service
        bookingDTO.setBookingStatus(bookingEntitySaved.getBookingStatus());
        bookingDTO.setBookingId(bookingEntity.getBookingId());
        // kafka publish payment request
        this.bookingServiceKafkaPublisher.publishToPaymentRequestTopic(bookingDTO);

        return bookingDTO;

    }


    public List<BookingDTO> getBooking() {
        List<BookingEntity> bookingEntityList = respository.findAll();
        List<BookingDTO> listBookingDto = bookingEntityList.stream().map(ent -> bookingMapper.toBookingDTO(ent)).toList();
        return listBookingDto;
    }

    @Override
    @Transactional
    public void processBooking(BookingDTO bookingDTO) {
        Optional<BookingEntity> optionalBookingEntity = this.respository.findById(bookingDTO.getBookingId());
        if (optionalBookingEntity.isPresent()) {
            BookingEntity bookingEntity = optionalBookingEntity.get();
            bookingEntity.setBookingStatus(bookingDTO.getBookingStatus());
        }
    }

}
