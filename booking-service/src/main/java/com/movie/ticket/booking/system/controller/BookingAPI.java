package com.movie.ticket.booking.system.controller;



import com.movie.ticket.booking.system.constants.LoggerConstants;
import com.movie.ticket.booking.system.dtos.BookingDTO;
import com.movie.ticket.booking.system.dtos.BookingStatus;
import com.movie.ticket.booking.system.services.BookingService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/bookings")
@Slf4j
public class BookingAPI {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingDTO> createBooking(@Valid @RequestBody BookingDTO bookingDTO) {
        log.info(LoggerConstants.ENTERED_CONTROLLER_MESSAGE.getValue(),"create booking",this.getClass(),bookingDTO.toString());
        BookingDTO bookingdto = bookingService.createBooking(bookingDTO);
        log.info(LoggerConstants.EXITING_CONTROLLER_MESSAGE.getValue(),"create booking",this.getClass(),bookingDTO.toString());
        return new ResponseEntity<>(bookingdto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<BookingDTO>> getBooking() {
        log.info(LoggerConstants.ENTERED_CONTROLLER_MESSAGE.getValue(),"create booking",this.getClass());
        List<BookingDTO> bookingList = bookingService.getBooking();
        log.info(LoggerConstants.EXITING_CONTROLLER_MESSAGE.getValue(),"create booking",this.getClass());
        return new ResponseEntity<>(bookingList, HttpStatus.OK);
    }

    @GetMapping("/traking/{bookingId}")
    public BookingDTO trakingBooking(@PathVariable("bookingId")UUID bookingId){
    return  null;
    }
}
