package ru.edu.pr15;

public class NotificationResult {
    private final boolean success;
    private final String message;

    public NotificationResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }

    public static NotificationResult ok(String message) {
        return new NotificationResult(true, message);
    }
    public static NotificationResult error(String message) {
        return new NotificationResult(false, message);
    }
}