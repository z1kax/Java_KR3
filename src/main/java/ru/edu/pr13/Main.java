package ru.edu.pr13;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        BookingRepository repo = new BookingRepository();
        BookingService service = new BookingService(repo);

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start1 = now.plusHours(1);
        LocalDateTime end1 = start1.plusMinutes(60); // 60 минут - подходит под вариант 8

        System.out.println("--- Создаем бронирование ---");
        Booking b1 = service.book("Room-1", start1, end1, now);
        System.out.println("Успешно создано: " + b1.getId());

        System.out.println("\n--- Пробуем пересечься ---");
        try {
            service.book("Room-1", start1.plusMinutes(30), end1.plusMinutes(30), now);
        } catch (Exception e) {
            System.out.println("Ожидаемая ошибка: " + e.getMessage());
        }

        System.out.println("\n--- Пробуем ровно встык (не должно быть ошибкой) ---");
        Booking b2 = service.book("Room-1", end1, end1.plusMinutes(60), now);
        System.out.println("Успешно создано встык: " + b2.getId());
    }
}