package org.example;

import org.example.notify.AppConfig;
import org.example.notify.LifeCycleBean;
import org.example.notify.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   public static void main(String[] args) {
//       ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//       UserService service =  context.getBean(UserService.class );
//
//       service.sendNotification("ram ram laadar");

       ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
       LifeCycleBean lifeCycleBean =  context.getBean(LifeCycleBean.class );

       lifeCycleBean.performTask();

    }
}
