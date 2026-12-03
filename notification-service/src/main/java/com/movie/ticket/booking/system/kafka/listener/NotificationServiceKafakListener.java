package com.movie.ticket.booking.system.kafka.listener;


import com.movie.ticket.booking.system.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationServiceKafakListener {

    private final ObjectMapper objectMapper;
    private final EmailService emailService;

    @KafkaListener(topics = "payment-response", groupId = "notificationservice")
    public void sendMessagetoTheEmail(String bookingDTOJson) {
        // logic to send email
        try {
            emailService.sendSimpleEmail("rohit729verma@gmail.com", "Hi subject", "body");
            log.info("email send successfully");
            System.out.println("email send successfully");
        } catch (Exception e) {
            System.out.println("error in email");
            log.info("errro on notifcation service kafka while sending the message::" + e.getMessage());
        }
    }
}