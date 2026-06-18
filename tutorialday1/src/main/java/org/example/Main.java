package org.example;

import org.example.notify.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   public static void main() {
       ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
       UserService service =  context.getBean("userServiceSms", UserService.class );

       service.sendNotification("ram ram laadar");
    }
}
