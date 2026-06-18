package org.example.notify;

public class SMSService implements NotificationService {
    public void notify(String message){
        System.out.println("SMS message : "+message);
    }
}
