package ru.edu.pr15;

public class NotificationRequest {
    // Вариант 8: дополнительное правило валидации - длина текста не более 45 символов
    public static final int MAX_MESSAGE_LENGTH = 45;

    private final ChannelType type;
    private final String recipient;
    private final String message;

    public NotificationRequest(ChannelType type, String recipient, String message) {
        if (type == null) throw new IllegalArgumentException("Тип канала не указан");
        if (recipient == null || recipient.isBlank()) throw new IllegalArgumentException("Адресат не указан");
        if (message == null || message.isBlank()) throw new IllegalArgumentException("Текст сообщения пуст");
        if (message.length() > MAX_MESSAGE_LENGTH) {
            throw new IllegalArgumentException("Текст длиннее " + MAX_MESSAGE_LENGTH + " символов (Вариант 8)");
        }
        this.type = type;
        this.recipient = recipient.trim();
        this.message = message;
    }
    public ChannelType getType() { return type; }
    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
}