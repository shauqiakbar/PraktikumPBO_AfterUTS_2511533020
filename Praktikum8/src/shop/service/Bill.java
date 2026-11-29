package shop.service;

/** Rincian tagihan hasil perhitungan satu pesanan. */
public record Bill(long subtotal, long discount, long shipping, long total) {
}
