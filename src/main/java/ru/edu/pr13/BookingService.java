package ru.edu.pr13;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class BookingService {
    private final BookingRepository repository;

    // Вариант 8: минимальная длительность 45 минут
    public static final long MIN_DURATION_MINUTES = 45;
    public static final long MAX_DURATION_HOURS = 8;

    public BookingService(BookingRepository repository) {
        this.repository = repository;
    }

    public Booking book(String roomId, LocalDateTime start, LocalDateTime end, LocalDateTime now) {
        // 1. Проверка границ (TODO A1)
        if (!start.isBefore(end)) {
            throw new IllegalArgumentException("Время окончания должно быть строго позже начала");
        }
        Duration duration = Duration.between(start, end);
        if (duration.toMinutes() < MIN_DURATION_MINUTES) {
            throw new IllegalArgumentException("Бронирование должно длиться минимум " + MIN_DURATION_MINUTES + " минут");
        }
        if (duration.toHours() > MAX_DURATION_HOURS) {
            throw new IllegalArgumentException("Бронирование не может длиться дольше " + MAX_DURATION_HOURS + " часов");
        }
        if (start.isBefore(now)) {
            throw new IllegalArgumentException("Нельзя бронировать в прошлом");
        }

        // 2. Проверка на пересечение (TODO A2)
        if (!isAvailable(roomId, start, end)) {
            throw new IllegalStateException("Комната занята в это время");
        }

        // 3. Создание
        Booking booking = new Booking(String.valueOf(System.currentTimeMillis()), roomId, start, end);
        repository.save(booking);
        return booking;
    }

    public boolean isAvailable(String roomId, LocalDateTime start, LocalDateTime end) {
        List<Booking> existing = repository.findByRoom(roomId);
        for (Booking b : existing) {
            if (overlaps(b, start, end)) {
                return false;
            }
        }
        return true;
    }

    private boolean overlaps(Booking existing, LocalDateTime newStart, LocalDateTime newEnd) {
        // Главная формула: startA < endB И startB < endA
        return existing.getStart().isBefore(newEnd) && newStart.isBefore(existing.getEnd());
    }
}