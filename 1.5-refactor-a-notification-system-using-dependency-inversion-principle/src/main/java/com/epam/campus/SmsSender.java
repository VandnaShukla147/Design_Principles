package com.epam.campus;

public class SmsSender implements INotificationSender{
    @Override
    public void sendNotification(){
        System.out.println("SMS notification sent.");
    }
}