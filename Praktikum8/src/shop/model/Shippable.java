package shop.model;

/** Kontrak produk fisik yang memiliki berat dan dikirim kurir. */
public interface Shippable {
    /** Berat dalam gram, untuk menghitung ongkir. */
    int getWeightGram();
}
