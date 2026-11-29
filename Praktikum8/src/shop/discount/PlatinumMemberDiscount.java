package shop.discount;

/** Strategi diskon 20% untuk member PLATINUM. */
public class PlatinumMemberDiscount implements DiscountStrategy {
    private static final int PLATINUM_PERCENT = 20;

    @Override
    public long calculate(long subtotal) {
        return subtotal * PLATINUM_PERCENT / 100;
    }
}
