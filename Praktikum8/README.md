# Praktikum 08 OOP - SOLID Principles (Toko Online UMKM)

Proyek hasil refactoring kode *Toko Online UMKM* menerapkan kelima prinsip SOLID:
- **SRP (L2):** Memecah `OrderProcessor` menjadi `Bill`, `OrderCalculator`, `InvoicePrinter`, `Notifier`, dan `CheckoutService`.
- **OCP + DIP (L3):** Menambahkan `DiscountStrategy` (`NoDiscount`, `GoldMemberDiscount`, `PlatinumMemberDiscount`), `QrisPayment`, dan `FakePaymentMethod` + `FakeCheckoutDemo`.
- **LSP + ISP (L4):** Memisahkan `CatalogItem` dengan `Shippable` (`PhysicalProduct`) dan `Downloadable` (`DigitalProduct`) tanpa `UnsupportedOperationException`.
- **Tantangan A & B:** Abstraksi `ShippingRate` (`RegularRate`, `SameDayRate`) dan `NotificationChannel` (`SmsChannel`, `WhatsAppChannel`, `EmailChannel`).

## Cara Menjalankan di VS Code / Terminal
```bash
# Kompilasi semua file Java ke folder bin
mkdir -p bin
javac -d bin $(find src -name "*.java")

# Jalankan SelfCheck (target: 20/20 + Tantangan A & B TERDETEKSI)
java -cp bin tools.SelfCheck

# Jalankan FakeCheckoutDemo
java -cp bin shop.testdouble.FakeCheckoutDemo
```
