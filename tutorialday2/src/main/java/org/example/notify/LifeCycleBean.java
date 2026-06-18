package org.example.notify;


import org.springframework.stereotype.Component;

public class LifeCycleBean {
    private NotificationService notificationService;

    LifeCycleBean(NotificationService notificationService){
        System.out.println("bean initialized and dependency injected");
        this.notificationService=notificationService;
    }

    public void init(){
        System.out.println("@Postcontruct bean");
    }

    public void performTask(){
        System.out.println("Task Performed");
    }

    public void cleanup(){
        System.out.print("Cleaned up");
    }
}
