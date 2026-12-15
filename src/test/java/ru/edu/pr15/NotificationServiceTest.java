package ru.edu.pr15;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class NotificationServiceTest {

    private final NotificationService service = new NotificationService(new ChannelFactory());

    @Test
    void validEmail() {
        var res = service.notify(new NotificationRequest(ChannelType.EMAIL, "a@b.ru", "Привет"));
        assertTrue(res.isSuccess());
    }

    @Test
    void invalidEmailFormat() {
        var res = service.notify(new NotificationRequest(ChannelType.EMAIL, "ab.ru", "Привет"));
        assertFalse(res.isSuccess());
    }

    @Test
    void validSms() {
        var res = service.notify(new NotificationRequest(ChannelType.SMS, "+79990001122", "Привет"));
        assertTrue(res.isSuccess());
    }

    @Test
    void invalidSms() {
        var res = service.notify(new NotificationRequest(ChannelType.SMS, "89990001122", "Привет"));
        assertFalse(res.isSuccess());
    }

    @Test
    void validInternal() {
        var res = service.notify(new NotificationRequest(ChannelType.INTERNAL, "user_1", "Привет"));
        assertTrue(res.isSuccess());
    }

    @Test
    void messageLength44Ok() {
        String msg = "a".repeat(44);
        assertDoesNotThrow(() -> new NotificationRequest(ChannelType.EMAIL, "a@b.ru", msg));
    }

    @Test
    void messageLength45Ok() {
        String msg = "a".repeat(45);
        assertDoesNotThrow(() -> new NotificationRequest(ChannelType.EMAIL, "a@b.ru", msg));
    }

    @Test
    void messageLength46Throws() {
        String msg = "a".repeat(46);
        assertThrows(IllegalArgumentException.class, () -> new NotificationRequest(ChannelType.EMAIL, "a@b.ru", msg));
    }

    @Test
    void blankRecipientThrows() {
        assertThrows(IllegalArgumentException.class, () -> new NotificationRequest(ChannelType.EMAIL, "   ", "Текст"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"a@b.ru", "test@mail.com"})
    void validEmailsParameterized(String email) {
        assertTrue(service.notify(new NotificationRequest(ChannelType.EMAIL, email, "Ок")).isSuccess());
    }
}