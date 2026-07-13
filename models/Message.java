package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Message{
    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:dd/MM/yyyy");
    private int id;
    private String sender;
    private String receiver;
    private String message;
    private LocalDateTime timestamp;

    public Message(int id, String sender, String receiver, String message, LocalDateTime timestamp){
        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.message = message;
        this.timestamp = timestamp;
    }

    //Getters
    public int getID(){return id;}
    public String getSender(){return sender;}
    public String getReceiver(){return receiver;}
    public String getMessage(){return message;}
    public LocalDateTime getTimestamp(){return timestamp;}

    public String getFormattedTime(){
        return timestamp != null ? timestamp.format(fmt) : "";
    }
}