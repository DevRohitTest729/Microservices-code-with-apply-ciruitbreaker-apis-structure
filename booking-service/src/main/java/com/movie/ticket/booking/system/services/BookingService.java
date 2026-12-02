package com.movie.ticket.booking.system.services;

import com.movie.ticket.booking.system.dtos.BookingDTO;


import java.util.List;

public interface BookingService {

    BookingDTO createBooking(BookingDTO bookingDTO);

    public List<BookingDTO> getBooking();

    public void processBooking(BookingDTO bookingDTO);
}
