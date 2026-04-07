package com.example.emailsendproducer;

// kafka 에 전달할 메시지
public class EmailSendMessage {
    private String from; // 발신자
    private String to; // 수신자
    private String subject; // 제목
    private String body; // 내용

    public EmailSendMessage(String from, String to, String subject, String body) {
        this.from = from;
        this.to = to;
        this.subject = subject;
        this.body = body;
    }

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
