package shop.model;

/** Kontrak dasar semua barang di katalog toko. */
public interface CatalogItem {
    String getSku();

    String getName();

    long getPrice();
}
