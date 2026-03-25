package org.ex.sendservice2;

import org.springframework.stereotype.Service;

@Service
public class NotificationManager {
    private final NotificationSevice notificationSevice;

    public NotificationManager(NotificationSevice notificationSevice) {
        this.notificationSevice = notificationSevice;
    }

    public void sendNotification(String message){
        notificationSevice.send(message);
    }
}
