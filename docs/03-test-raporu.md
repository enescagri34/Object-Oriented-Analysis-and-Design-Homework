# Akıllı Tedarik ve Lojistik Yönetim Sistemi - Test Raporu

---

# 1. API Test Raporu

Bu rapor, "Smart Supply Logistics Management System" projesinin backend API uç noktalarının test sonuçlarını ve sistemin işleyişini belgelemektedir.

## 1.1 Test Ortamı ve Araçlar
- **API Test Aracı:** Postman
- **Base URL:** `http://localhost:8080`
- **Backend:** Java Spring Boot / PostgreSQL Docker

## 1.2 Test Edilen Ana Senaryolar
1.  **Ürün Listeleme:** Katalogdaki ürünlerin ve stok durumlarının kontrolü.
2.  **Sipariş Oluşturma:** Yeni siparişin `PENDING` durumunda başlatılması.
3.  **Ödeme İşlemi:** Strategy Pattern ile ödeme alma ve durumun `APPROVED` olması.
4.  **Kargo ve Sevkiyat:** Adapter ve Decorator desenleri ile takip numarası üretimi ve fiyatlandırma.
5.  **Teslimat:** Sürecin `DELIVERED` durumu ile başarıyla sonlandırılması.
6.  **Negatif Senaryo:** Teslim edilmiş bir siparişin iptal edilmeye çalışılmasının engellenmesi (State Pattern doğrulaması).

## 1.3 Endpoint Test Tablosu

| No | Endpoint | Method | Amaç | Beklenen Sonuç | Durum |
|---|---|---|---|---|---|
| 1 | `/api/health` | GET | Sağlık Kontrolü | `{"status": "UP"}` | Başarılı |
| 2 | `/api/products` | GET | Ürün Listeleme | Ürünlerin listelenmesi | Başarılı |
| 3 | `/api/orders` | POST | Sipariş Oluşturma | `PENDING` sipariş | Başarılı |
| 4 | `/api/payments/pay` | POST | Ödeme Yapma | `APPROVED` sipariş | Başarılı |
| 5 | `/api/shipments` | POST | Kargo Oluşturma | `SHIPPED` + Takip No | Başarılı |
| 6 | `/api/order-process/create-and-pay` | POST | Facade İşlemi | Tek adımda sipariş & ödeme | Başarılı |

---

# 2. Unit Test Raporu

Bu rapor, JUnit 5 ve Mockito kullanılarak yazılan birim testlerin (unit tests) kapsamını ve tasarım desenlerinin doğrulanmasını belgelemektedir.

## 2.1 Test Framework ve Çalıştırma
- **Araçlar:** JUnit 5, Mockito
- **Komut:** `mvn test`

## 2.2 Test Edilen Tasarım Desenleri

| Tasarım Deseni | Test Sınıfı | Doğrulanan Davranış | Sonuç |
|---|---|---|---|
| **Factory Method** | `ProductFactoryTest` | Doğru ürün nesnesinin (Basit/Bileşik) üretilmesi. | Başarılı |
| **State** | `OrderStateTest` | Geçerli durum geçişleri ve kısıtlı iptal kuralları. | Başarılı |
| **Strategy** | `PaymentStrategyTest` | Ödeme yönteminin çalışma zamanında seçilmesi. | Başarılı |
| **Decorator** | `ShippingCostDecoratorTest` | Dinamik ve kümülatif ek hizmet fiyatlandırması. | Başarılı |
| **Adapter** | `CargoAdapterTest` | Farklı kargo API'lerinin ortak arayüze uyumu. | Başarılı |
| **Observer** | `StockServiceTest` | Kritik stok seviyesi değişimlerinde bildirim tetiklenmesi. | Başarılı |

---

# 3. Genel Değerlendirme ve Sonuç

Sistem hem birim testler hem de API testleri ile kapsamlı bir şekilde doğrulanmıştır. Tasarım desenlerinin (State, Strategy, Adapter vb.) iş kurallarıyla uyumlu çalıştığı, geçersiz işlemlerin sistem tarafından başarıyla engellendiği görülmüştür. Proje, teslimat ve sunum için teknik olarak stabil durumdadır.

---
