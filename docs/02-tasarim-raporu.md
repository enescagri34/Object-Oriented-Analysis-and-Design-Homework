# Akıllı Tedarik ve Lojistik Yönetim Sistemi - Tasarım Raporu

---

# 1. Projenin Genel Mimarisi

Smart Supply Logistics Management System (Akıllı Tedarik ve Lojistik Yönetim Sistemi), modern web uygulamaları standartlarına uygun olarak tasarlanmış dağıtık bir sistemdir. Sistem temelde Frontend (İstemci), Backend (Sunucu) ve Veritabanı olmak üzere üç ana bileşenden oluşmaktadır.

## Frontend, Backend ve Database Ayrımı

*   **Frontend (İstemci):** Kullanıcı arayüzü React ile geliştirilmiştir. Backend ile REST API üzerinden iletişim kurar.
*   **Backend (Sunucu):** Java Spring Boot 3.3.5 (Java 24) ile geliştirilmiştir. Merkezi iş mantığı, veri doğrulama ve yetkilendirmeleri yönetir.
*   **Database (Veritabanı):** PostgreSQL veritabanıdır. Sadece Backend üzerinden erişilebilir durumdadır.

## MVC Mimarisinin Projedeki Karşılığı

Proje, Model-View-Controller (MVC) tasarım desenini temel alarak yapılandırılmıştır:
*   **Model:** Domain entity'leri ve veri yapılarını temsil eder.
*   **View:** React tabanlı kullanıcı arayüzü bileşenleridir.
*   **Controller:** Spring Boot REST Controller'lar bu görevi üstlenir.

---

# 2. SOLID Prensipleri ve Proje Adaptasyonu

Smart Supply Logistics Management System projesinde temiz, sürdürülebilir ve esnek bir kod tabanı oluşturmak amacıyla SOLID prensiplerine sıkı sıkıya bağlı kalınmıştır.

## 1. Single Responsibility Principle (SRP)
Her sınıf sadece bir amaca hizmet eder. Örneğin, `OrderRepository` sadece veritabanı işlemlerinden sorumluyken, `NotificationService` sadece müşteriye bildirim göndermekten sorumludur.

## 2. Open/Closed Principle (OCP)
Sistem yeni özellikler için genişlemeye açık, değişime kapalıdır. Yeni bir ödeme yöntemi (`CryptoPaymentStrategy`) eklendiğinde mevcut `PaymentService` koduna dokunulmaz.

## 3. Liskov Substitution Principle (LSP)
Alt sınıflar, üst sınıfların yerine geçebilir. Tüm kargo firmaları (`Aras`, `Yurtici`) `CargoAdapter` arayüzünü tam ve tutarlı bir şekilde uygular.

## 4. Interface Segregation Principle (ISP)
İstemciler kullanmadıkları metodlara zorlanmaz. Arayüzler spesifik ve amaca yönelik olarak bölünmüştür.

## 5. Dependency Inversion Principle (DIP)
Üst seviye modüller alt seviye modüllere değil, soyutlamalara bağlıdır. Spring Framework'ün Dependency Injection özelliği ile arayüzler üzerinden haberleşme sağlanır.

---

# 3. Tasarım Desenleri (Design Patterns)

Proje, tekrar eden yazılım problemlerine standart solutions getirmek için çeşitli tasarım desenlerini (Design Patterns) benimsemiştir.

## Creational Patterns (Yaratımsal Desenler)

### Factory Method
*   **Problem:** Basit ve bileşik ürün üretim mantığının ayrılması.
*   **İlgili Sınıflar:** `ProductFactory`, `SimpleProductFactory`, `CompositeProductFactory`.

### Builder
*   **Problem:** Çok parametreli sipariş (Order) nesnesinin oluşturulma zorluğu.
*   **İlgili Sınıflar:** `Order`, `OrderBuilder` (Lombok).

### Singleton
*   **Problem:** Merkezi ve tekil loglama servisi ihtiyacı.
*   **İlgili Sınıflar:** `AuditLogger` (Spring Singleton Bean).

## Structural Patterns (Yapısal Desenler)

### Adapter
*   **Problem:** Farklı kargo firması API'lerinin uyumsuzluğu.
*   **İlgili Sınıflar:** `CargoAdapter`, `ArasCargoAdapter`, `YurticiCargoAdapter`.

### Decorator
*   **Problem:** Kargo ücretine dinamik ek hizmetlerin (Sigorta vb.) eklenmesi.
*   **İlgili Sınıflar:** `ShippingCost`, `ShippingCostDecorator`, `InsuredShippingDecorator`.

### Facade
*   **Problem:** Sipariş, ödeme ve stok süreçlerinin karmaşık koordinasyonu.
*   **İlgili Sınıflar:** `OrderProcessFacade`.

## Behavioral Patterns (Davranışsal Desenler)

### State
*   **Problem:** Sipariş durum geçişlerinin if-else kalabalığı olmadan yönetilmesi.
*   **İlgili Sınıflar:** `OrderState`, `PendingState`, `ApprovedState`, `ShippedState`.

### Strategy
*   **Problem:** Ödeme yöntemlerinin (Kart, Havale) dinamik seçilmesi.
*   **İlgili Sınıflar:** `PaymentStrategy`, `CreditCardPaymentStrategy`.

### Observer
*   **Problem:** Stok eşik altına düştüğünde farklı birimlere bildirim gitmesi.
*   **İlgili Sınıflar:** `StockSubject`, `NotificationObserver`, `EmailNotificationObserver`.

---

# 4. Tasarım Deseni Karar Tablosu

| Süreç | Karşılaşılan Problem | Seçilen Tasarım Deseni | Neden Bu Desen? |
| :--- | :--- | :--- | :--- |
| **Ürün oluşturma** | Ürünlerin (tekli vs. paket) mantığının farklı olması. | **Factory Method** | Yeni ürün yapıları eklendiğinde istemci kod değiştirilmez (OCP). |
| **Sipariş oluşturma** | Çok parametreli nesne inşası. | **Builder** | Zincirleme metot çağrılarıyla kod okunabilirliğini artırır. |
| **Merkezi loglama** | Tek bir merkezden tutarlı erişim. | **Singleton** | Tüm sistemde tek bir nesne ile bellek optimizasyonu sağlar. |
| **Kargo entegrasyonu** | Uyumsuz kargo API'leri. | **Adapter** | Tüm API'leri tek bir arayüze standartlaştırır. |
| **Kargo ek hizmetleri** | Dinamik özellik ekleme ihtiyacı. | **Decorator** | Çalışma zamanında esnek özellik atamayı sağlar. |
| **İş akışı koordinasyonu** | Servisler arası karmaşık ilişki. | **Facade** | Controller'ı karmaşadan kurtarır ve sistemi basitleştirir. |
| **Durum geçişleri** | Karmaşık if-else yığınları. | **State** | Duruma özel davranışları sınıflara bölerek yönetimi kolaylaştırır. |
| **Ödeme yöntemleri** | Farklı algoritmaların seçilmesi. | **Strategy** | Ödeme modellerini kapsülleyerek esnek tak-çıkar yapı sağlar. |
| **Stok bildirimleri** | Bildirim birimleri arasındaki bağımlılık. | **Observer** | Bildirim kanallarını sistemden izole eder, eklemeyi kolaylaştırır. |

---
