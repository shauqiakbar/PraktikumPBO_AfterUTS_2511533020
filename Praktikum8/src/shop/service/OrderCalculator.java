package shop.service;

import shop.discount.DiscountStrategy;
import shop.model.Order;
import shop.model.Shippable;
import shop.shipping.RegularRate;
import shop.shipping.ShippingRate;

/** Menghitung subtotal, diskon, ongkir, dan total tagihan pesanan. */
public class OrderCalculator {
    private final ShippingRate shippingRate;

    public OrderCalculator(long ratePerKg) {
        this(new RegularRate(ratePerKg));
    }

    public OrderCalculator(ShippingRate shippingRate) {
        this.shippingRate = shippingRate;
    }

    public Bill calculate(Order order, DiscountStrategy discountStrategy) {
        long subtotal = 0;
        int grams = 0;
        for (Order.Line line : order.lines()) {
            subtotal += line.total();
            if (line.product() instanceof Shippable shippable) {
                grams += shippable.getWeightGram() * line.qty();
            }
        }
        long discount = discountStrategy.calculate(subtotal);
        long shipping = shippingRate.calculate(grams);
        long total = subtotal - discount + shipping;
        return new Bill(subtotal, discount, shipping, total);
    }
}
