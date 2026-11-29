package shop.discount;

/** Kontrak strategi perhitungan diskon pesanan. */
public interface DiscountStrategy {
    long calculate(long subtotal);
}
