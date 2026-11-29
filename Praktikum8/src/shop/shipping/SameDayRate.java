package shop.shipping;

/** Tarif ongkos kirim Same Day (Tantangan A). */
public class SameDayRate implements ShippingRate {
    private final long baseFee;
    private final long ratePerKg;

    public SameDayRate() {
        this(15_000L, 5_000L);
    }

    public SameDayRate(long baseFee, long ratePerKg) {
        this.baseFee = baseFee;
        this.ratePerKg = ratePerKg;
    }

    @Override
    public long calculate(int totalGrams) {
        if (totalGrams <= 0) {
            return 0;
        }
        return baseFee + ((totalGrams + 999L) / 1000L) * ratePerKg;
    }
}
