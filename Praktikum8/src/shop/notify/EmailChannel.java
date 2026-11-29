package shop.notify;

/** Saluran notifikasi melalui Email. */
public class EmailChannel implements NotificationChannel {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[EMAIL] " + recipient + ": " + message);
    }
}
