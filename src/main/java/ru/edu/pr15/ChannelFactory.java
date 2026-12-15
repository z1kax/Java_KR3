package ru.edu.pr15;

import java.util.List;

public class ChannelFactory {
    private final List<NotificationChannel> channels;

    public ChannelFactory(List<NotificationChannel> channels) {
        this.channels = channels;
    }

    public ChannelFactory() {
        this(List.of(new EmailChannel(), new SmsChannel(), new InternalChannel()));
    }

    public NotificationChannel get(ChannelType type) {
        return channels.stream()
                .filter(c -> c.getType() == type)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Канал не найден: " + type));
    }
}