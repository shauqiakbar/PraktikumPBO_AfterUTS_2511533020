package shop.shipping;

/** Tarif ongkos kirim reguler per kilogram (pembulatan ke atas). */
public class RegularRate implements ShippingRate {
    private final long ratePerKg;

    public RegularRate(long ratePerKg) {
        this.ratePerKg = ratePerKg;
    }

    @Override
    public long calculate(int totalGrams) {
        if (totalGrams <= 0) {
            return 0;
        }
        return ((totalGrams + 999L) / 1000L) * ratePerKg;
    }
}
