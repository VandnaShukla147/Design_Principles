package com.epam.campus;
/**
 * Abstraction for sending notifications.
 * High-level modules depend on this interface,
 * not on concrete implementations.
 */
public interface INotificationSender {

    /**
     * Sends a notification.
     */
    
    void sendNotification();
    
}
