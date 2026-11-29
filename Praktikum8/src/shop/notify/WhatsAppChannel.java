package shop.notify;

/** Saluran notifikasi melalui WhatsApp. */
public class WhatsAppChannel implements NotificationChannel {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[WA] " + recipient + ": " + message);
    }
}
