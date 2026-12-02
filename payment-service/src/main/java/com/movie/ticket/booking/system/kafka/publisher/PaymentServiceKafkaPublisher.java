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
public class PaymentServiceKafkaPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void pushDataToPaymentResponseTopic(BookingDTO bookingDTO) {
        try {
            log.info("publishing booking details back to payment response topic::{}", bookingDTO);
            String bookingDtoString = objectMapper.writeValueAsString(bookingDTO);
            System.out.println("11111111111");
            System.out.println(bookingDtoString);
            this.kafkaTemplate.send("payment-response",bookingDtoString);
            System.out.println(bookingDTO);
        } catch (Exception e) {
            log.error(e.getMessage());
        }

    }

}
