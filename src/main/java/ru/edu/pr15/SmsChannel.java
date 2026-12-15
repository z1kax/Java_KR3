package ru.edu.pr15;

public class SmsChannel implements NotificationChannel {

    @Override
    public ChannelType getType() {
        return ChannelType.SMS;
    }

    @Override
    public boolean supports(NotificationRequest request) {
        if (request.getType() != ChannelType.SMS) return false;
        return request.getRecipient().matches("\\+\\d{10,15}");
    }

    @Override
    public NotificationResult send(NotificationRequest request) {
        if (!supports(request)) return NotificationResult.error("Некорректный телефон: " + request.getRecipient());
        return NotificationResult.ok("SMS отправлено на " + request.getRecipient());
    }
}