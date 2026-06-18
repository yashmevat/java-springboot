package org.example.notify;


import org.springframework.stereotype.Component;


public class SMSService implements NotificationService {
    public void notify(String message){
        System.out.println("SMS message : "+message);
    }
}
