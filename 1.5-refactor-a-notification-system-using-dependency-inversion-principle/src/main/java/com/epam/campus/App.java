package com.epam.campus;

/**
 * Demonstrates Dependency Inversion Principle
 * by injecting different notification senders
 * into the NotificationService.
 */
public class App {
    public static void main(String[] args) {

        INotificationSender emailSender = new EmailSender();
        NotificationService emailService =
                new NotificationService(emailSender);
        emailService.notifyUser();

        INotificationSender smsSender = new SmsSender();
        NotificationService smsService =
                new NotificationService(smsSender);
        smsService.notifyUser();
    }
}
