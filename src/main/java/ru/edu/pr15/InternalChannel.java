package ru.edu.pr15;

public class InternalChannel implements NotificationChannel {

    @Override
    public ChannelType getType() {
        return ChannelType.INTERNAL;
    }

    @Override
    public boolean supports(NotificationRequest request) {
        if (request.getType() != ChannelType.INTERNAL) return false;
        return request.getRecipient().matches("[a-zA-Z0-9_]{3,30}");
    }

    @Override
    public NotificationResult send(NotificationRequest request) {
        if (!supports(request)) return NotificationResult.error("Некорректный логин: " + request.getRecipient());
        return NotificationResult.ok("Внутреннее уведомление отправлено: " + request.getRecipient());
    }
}