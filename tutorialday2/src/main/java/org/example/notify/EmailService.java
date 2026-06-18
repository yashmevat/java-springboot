package org.example.notify;


import org.springframework.stereotype.Component;

@Component("emailService")
public class EmailService implements NotificationService {
    public void notify(String message){
        System.out.println("email message : "+message);
    }
}
