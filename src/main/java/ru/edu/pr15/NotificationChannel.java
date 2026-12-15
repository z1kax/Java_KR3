package ru.edu.pr15;

public interface NotificationChannel {
    ChannelType getType();
    boolean supports(NotificationRequest request);
    NotificationResult send(NotificationRequest request);
}