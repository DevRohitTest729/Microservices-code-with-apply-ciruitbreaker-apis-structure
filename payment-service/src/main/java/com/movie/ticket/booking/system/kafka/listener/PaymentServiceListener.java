package com.movie.ticket.booking.system.kafka.listener;


import com.movie.ticket.booking.system.dtos.BookingDTO;
import com.movie.ticket.booking.system.service.PaymentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
@AllArgsConstructor
public class PaymentServiceListener {

    private final ObjectMapper objectMapper;
    private final PaymentService paymentService;


    @KafkaListener(topics = "payment-request", groupId = "paymentgroup")
    public void pullFromPaymentRequestTopic(String bookingDTO) {
        log.info("received booking details from payment request kafka topics::" + bookingDTO);
        BookingDTO bookingDTOReceived = objectMapper.readValue(bookingDTO, BookingDTO.class);
        System.out.println(bookingDTOReceived);
        paymentService.processPayment(bookingDTOReceived);
        System.out.println(bookingDTOReceived);
        log.info("payment-service booking bto json from topics" + bookingDTO);
    }
}
