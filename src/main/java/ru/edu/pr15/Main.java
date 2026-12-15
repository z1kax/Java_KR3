package ru.edu.pr15;

public class Main {
    public static void main(String[] args) {
        ChannelFactory factory = new ChannelFactory();
        NotificationService service = new NotificationService(factory);

        System.out.println(service.notify(new NotificationRequest(ChannelType.EMAIL, "user@test.ru", "Короткое сообщение")).getMessage());
        System.out.println(service.notify(new NotificationRequest(ChannelType.SMS, "+79991234567", "СМС текст")).getMessage());
        System.out.println(service.notify(new NotificationRequest(ChannelType.INTERNAL, "ivan_01", "Внутреннее")).getMessage());

        System.out.println("\n--- Ошибки ---");
        System.out.println(service.notify(new NotificationRequest(ChannelType.EMAIL, "bad_email", "Текст")).getMessage());

        try {
            new NotificationRequest(ChannelType.EMAIL, "user@test.ru",
                    "Этот текст точно длиннее сорока пяти символов, поэтому должен упасть");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка валидации (Вариант 8): " + e.getMessage());
        }
    }
}