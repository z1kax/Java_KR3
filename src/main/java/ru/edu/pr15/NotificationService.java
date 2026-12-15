package ru.edu.pr15;

public class NotificationService {
    private final ChannelFactory factory;

    public NotificationService(ChannelFactory factory) {
        this.factory = factory;
    }

    public NotificationResult notify(NotificationRequest request) {
        if (request == null) {
            return NotificationResult.error("Запрос не передан");
        }
        NotificationChannel channel = factory.get(request.getType());
        if (!channel.supports(request)) {
            return NotificationResult.error("Канал не поддерживает адресата: " + request.getRecipient());
        }
        return channel.send(request);
    }
}