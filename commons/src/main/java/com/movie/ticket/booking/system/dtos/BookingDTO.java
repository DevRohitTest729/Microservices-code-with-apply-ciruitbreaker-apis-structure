package com.movie.ticket.booking.system.dtos;


import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookingDTO {

    private UUID bookingId;
    @NotBlank(message = "UserId is required")
    @NotNull(message = "UserId must not be null")
    private String userId;
    @Positive(message = "MovieId is mandatory")
    @NotNull(message = "MovieId must not be null")
    private Integer movieId;

    @NotNull(message = "User must have booked at least one seat")
    @Size(min = 1,message = "User must have booked at least one seat")
    private List<String> seats;
    @NotNull(message = "Show date is mandatory")
    private LocalDate showDate;
    @NotNull(message = "Show time is mandatory")
    private LocalTime showTime;
    @NotNull(message = "Booking amount is mandatory")
    @Positive(message = "Amount must be greater than zero")
    @DecimalMin(value = "50.00", inclusive = false,
            message = "Booking amount must be greater than 50")
    private Double bookingAmt;
    private BookingStatus bookingStatus;
}
