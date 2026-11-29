package shop.shipping;

/** Kontrak perhitungan tarif ongkos kirim berdasarkan total berat (gram). */
public interface ShippingRate {
    long calculate(int totalGrams);
}
