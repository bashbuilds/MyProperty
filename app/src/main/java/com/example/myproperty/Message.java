package com.example.myproperty;

public class Message {

    private final String message;
    private final String senderEmail;
    private final String receiverEmail;
    private final String time;

    public Message(
            String message,
            String senderEmail,
            String receiverEmail,
            String time) {

        this.message = message;
        this.senderEmail = senderEmail;
        this.receiverEmail = receiverEmail;
        this.time = time;
    }

    public String getMessage() {
        return message;
    }

    public String getSenderEmail() {
        return senderEmail;
    }

    public String getReceiverEmail() {
        return receiverEmail;
    }

    public String getTime() {
        return time;
    }
}
