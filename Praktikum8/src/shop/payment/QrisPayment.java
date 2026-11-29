package shop.payment;

import shop.exception.PaymentFailedException;

/** Metode pembayaran melalui QRIS. */
public class QrisPayment implements PaymentMethod {
    @Override
    public String name() {
        return "QRIS";
    }

    @Override
    public void pay(long amount) throws PaymentFailedException {
        if (amount < 0) {
            throw new PaymentFailedException("Nominal QRIS tidak valid: " + amount);
        }
    }
}
