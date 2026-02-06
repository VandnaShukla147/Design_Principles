package com.epam.campus;

public class EmailSender implements INotificationSender{
    @Override 
    public void sendNotification(){
        System.out.println("Email notification sent.");
    }
}