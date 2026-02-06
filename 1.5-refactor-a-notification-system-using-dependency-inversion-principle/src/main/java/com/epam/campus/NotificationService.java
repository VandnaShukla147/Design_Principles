package com.epam.campus;

public class NotificationService {

    private INotificationSender notificationSender;

     /**
     * Constructor-based dependency injection.
     *
     * @param notificationSender implementation of INotificationSender
     */

     public NotificationService(INotificationSender notificationSender) {
        this.notificationSender = notificationSender;
    }
    public void notifyUser() {
        notificationSender.sendNotification();
    }
}
