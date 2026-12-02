package com.movie.ticket.booking.system.kafka.publisher;

import com.movie.ticket.booking.system.dtos.BookingDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
@RequiredArgsConstructor
public class BookingServiceKafkaPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public  void publishToPaymentRequestTopic(BookingDTO bookingDetailsJson){
        log.info("publishing booking details to payment request topic");
        try {
            this.kafkaTemplate.send("payment-request",objectMapper.writeValueAsString(bookingDetailsJson));
        }catch (Exception err){
            log.error("Error while publishing the data to payment request topic");
        }
    }
}
