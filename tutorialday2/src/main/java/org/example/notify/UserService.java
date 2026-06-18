package org.example.notify;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class UserService {
    private NotificationService obj;

    @Autowired
    UserService(NotificationService obj){
        this.obj = obj;
    }

    public void setNotificationService(NotificationService notificationService) {
        this.obj = notificationService;
    }


    public void sendNotification(String message){
        obj.notify(message);
    }
}
