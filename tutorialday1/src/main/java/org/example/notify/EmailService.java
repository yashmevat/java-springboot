package org.example.notify;

public class EmailService implements NotificationService {
    public void notify(String message){
        System.out.println("email message : "+message);
    }
}
