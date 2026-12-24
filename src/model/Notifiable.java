package model;
public interface Notifiable {
    void sendNotification(String message);
    static String format(String message) { return "[HEALTH CENTRE] " + message; }
}