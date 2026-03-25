package org.ex.sendservice2;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service()
public class SMSNotificationSevice implements NotificationSevice{
    @Override
    public void send(String message) {
        System.out.println("This is sms "+ message);
    }
}
