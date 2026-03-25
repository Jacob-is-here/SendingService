package org.ex.sendservice2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SendService2Application {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SendService2Application.class, args);

        var nm = context.getBean(NotificationManager.class);
        nm.sendNotification("test");
    }

}
