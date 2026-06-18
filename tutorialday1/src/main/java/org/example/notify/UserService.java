package org.example.notify;

public class UserService {
    private NotificationService obj;
//    UserService(NotificationService obj){
//        this.obj = obj;
//    }

    public void setNotificationService(NotificationService notificationService) {
        this.obj = notificationService;
    }


    public void sendNotification(String message){
        obj.notify(message);
    }
}
