package com.example.emailsendproducer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    // KafkaTemplate : kafka 를 조작(메세지 저장/조회 등)할 수 있도록 만들어진 객체
    private final KafkaTemplate<String, String> kafkaTemplate; // KafkaTemplate<kafka 에 넣을 메시지(key, value) 타입 지정>

    public EmailService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEmail(SendEmailRequestDto sendEmailRequestDto) {
        // kafka 에 전달할 메시지 객체 생성 ( 사용자로부터 요청받은 정보를 가지고 생성했다. )
        EmailSendMessage emailSendMessage = new EmailSendMessage(
                sendEmailRequestDto.getFrom(),
                sendEmailRequestDto.getTo(),
                sendEmailRequestDto.getSubject(),
                sendEmailRequestDto.getBody()
        );

        // kafka 에 전달 ( "email.send" 라는 topic 에 메시지 전달 )
        this.kafkaTemplate.send("email.send", toJsonString(emailSendMessage));
    }

    // java 객체 -> String(Json Format) 으로 변환
    private String toJsonString(Object object) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
