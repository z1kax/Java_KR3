package ru.edu.pr15;

public class EmailChannel implements NotificationChannel {

    @Override
    public ChannelType getType() {
        return ChannelType.EMAIL;
    }

    @Override
    public boolean supports(NotificationRequest request) {
        if (request.getType() != ChannelType.EMAIL) return false;
        String[] parts = request.getRecipient().split("@", -1);
        return parts.length == 2 && !parts[0].isBlank() && !parts[1].isBlank();
    }

    @Override
    public NotificationResult send(NotificationRequest request) {
        if (!supports(request)) return NotificationResult.error("Некорректный email: " + request.getRecipient());
        return NotificationResult.ok("EMAIL отправлен на " + request.getRecipient());
    }
}