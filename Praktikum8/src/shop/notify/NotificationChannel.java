package shop.notify;

/** Kontrak saluran pengiriman notifikasi pembayaran (Tantangan B). */
public interface NotificationChannel {
    void send(String recipient, String message);
}
