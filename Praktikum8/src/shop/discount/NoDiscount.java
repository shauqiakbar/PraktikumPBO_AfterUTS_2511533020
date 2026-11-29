package shop.discount;

/** Strategi tanpa diskon untuk member biasa. */
public class NoDiscount implements DiscountStrategy {
    @Override
    public long calculate(long subtotal) {
        return 0;
    }
}
