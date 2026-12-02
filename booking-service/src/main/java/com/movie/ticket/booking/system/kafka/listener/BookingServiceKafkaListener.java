package com.movie.ticket.booking.system.kafka.listener;

import com.movie.ticket.booking.system.dtos.BookingDTO;
import com.movie.ticket.booking.system.services.BookingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
@RequiredArgsConstructor
public class BookingServiceKafkaListener {

    private final ObjectMapper objectMapper;
    private  final BookingService bookingService;

    @KafkaListener(topics = "payment-response", groupId = "paymentresponse1")
    public void receivedFromPaymentResponseTopics(String bookingDTOJson) {
        System.out.println("00000000000000000000000000000");
        System.out.println(bookingDTOJson);
        String bookingDTOJsonClean = objectMapper.readValue(bookingDTOJson, String.class);
        System.out.println(bookingDTOJsonClean);
        log.info("received confirmation on bookign details from payment - response kafka topic {}", bookingDTOJson);

        try {
            BookingDTO bookingDTO2 = objectMapper.readValue(bookingDTOJsonClean, BookingDTO.class);
            this.bookingService.processBooking(bookingDTO2);
            System.out.println(bookingDTO2);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            log.info("error while receiving confimation booking details from " + "payment-resposne kafka topics"+e.getMessage());

        }

    }

}
