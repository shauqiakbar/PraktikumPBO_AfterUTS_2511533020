package shop.model;

/** Kontrak produk digital yang memiliki tautan unduh. */
public interface Downloadable {
    /** Tautan unduh untuk produk digital. */
    String getDownloadLink();
}
