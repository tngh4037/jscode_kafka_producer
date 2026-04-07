package com.example.emailsendproducer;

// client 로 부터 받은 데이터
public class SendEmailRequestDto {
    private String from; // 발신자
    private String to; // 수신자
    private String subject; // 제목
    private String body; // 내용

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }
}
