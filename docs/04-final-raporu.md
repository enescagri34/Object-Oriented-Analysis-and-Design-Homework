# Smart Supply Logistics Management System Final Proje Raporu

## 1. Proje Özeti

Bu proje, tedarik, stok, sipariş, ödeme ve kargo süreçlerini yöneten bir Akıllı Tedarik ve Lojistik Yönetim Sistemi olarak geliştirilmiştir.

Projenin temel amacı:
- Ürün ve stok takibini sağlamak
- Sipariş yaşam döngüsünü yönetmek
- Ödeme yöntemlerini esnek şekilde desteklemek
- Kargo firmalarını ortak bir yapı üzerinden kullanmak
- Stok eşik bildirimi yapmak
- Kritik işlemleri loglamak
- Nesne yönelimli analiz ve tasarım prensiplerini gerçek bir sistem üzerinde uygulamak

## 2. Problem Tanımı

Geleneksel tedarik ve lojistik sistemlerinde ürün, stok, sipariş, ödeme ve kargo işlemleri farklı sorumluluklara sahiptir. Bu işlemlerin tek bir sınıf veya karmaşık if-else blokları ile yönetilmesi sistemi bakımı zor, genişletilmesi güç ve hataya açık hale getirir.

Bu projede bu problem, katmanlı mimari, SOLID prensipleri ve tasarım desenleri kullanılarak çözülmüştür.

## 3. Sistem Kapsamı

Sistem şu modülleri kapsar:

- Kullanıcı / Rol / Yetki yönetimi (RBAC)
- Ürün yönetimi (Basit ve bileşik ürün yapısı)
- Stok yönetimi ve stok hareketleri
- Stok eşik bildirimi (Kritik seviye uyarısı)
- Sipariş oluşturma ve durum geçişleri
- Ödeme işlemleri (Kredi kartı, Havale, Kripto)
- Kargo oluşturma ve fiyat hesaplama
- Ek kargo hizmetleri (Sigorta, Hassas Paket vb.)
- Audit loglama (Kritik işlem tarihçesi)
- React tabanlı modern frontend demo arayüzü

## 4. Kullanılan Teknolojiler

### Backend
- **Java 24:** Modern dil özellikleri ve en son kararlılık güncellemeleri.
- **Spring Boot 3.3.5:** Uygulama iskeleti ve bağımlılık yönetimi.
- **Spring Data JPA:** Veritabanı ORM katmanı.
- **PostgreSQL:** Veri saklama.
- **Maven:** Derleme ve paketleme.
- **Docker:** Veritabanı container yönetimi.

### Frontend
- **React:** Kullanıcı arayüzü geliştirme.
- **Vite:** Geliştirme ve build aracı.
- **Axios:** API iletişimi.
- **CSS:** Bileşen tabanlı modern arayüz tasarımı.

### Test
- **JUnit 5:** Birim testleri.
- **Mockito:** Mocking kütüphanesi.
- **Postman:** REST API uç nokta testleri.

## 5. Mimari Yapı

Proje, sorumlulukların net ayrımı için katmanlı mimari (Layered Architecture) yaklaşımıyla geliştirilmiştir.

### Controller Katmanı
HTTP isteklerini karşılar, verileri doğrular ve ilgili servis sınıflarını çağırır. Bu katman iş kuralı içermez, sadece yönlendirme ve API arayüzü sağlar.

### Service Katmanı
Sistemin kalbidir; iş kurallarının yürütüldüğü katmandır. Sipariş oluşturma, ödeme alma, stok güncelleme gibi işlemler arasındaki koordinasyon burada yönetilir.

### Repository Katmanı
Veritabanı işlemlerini yürütür. Spring Data JPA repository yapısı kullanılarak veritabanı erişimi soyutlanmıştır.

### Domain Katmanı
Sistemin ana iş nesnelerini (Entities) içerir. `Product`, `Order`, `Payment`, `Shipment`, `Stock` gibi sınıflar ve bunların iç iş kuralları bu katmandadır.

### DTO Katmanı
Request ve response modellerini içerir. API ile domain modeli arasında veri taşıma amacıyla kullanılır, böylece domain modelleri dış dünyaya doğrudan açılmamış olur.

### Pattern Paketleri
Factory, State, Strategy, Adapter, Decorator, Observer ve Facade gibi tasarım desenleri, sistemin diğer kısımlarından bağımsız, modüler paketler halinde uygulanmıştır.

## 6. Nesne Yönelimli Tasarım Yaklaşımı

Projede nesne yönelimli tasarımın dört temel prensibi aktif olarak uygulanmıştır:

- **Encapsulation (Kapsülleme):** Entity sınıfları kendi verilerini ve davranışlarını korur. Örneğin stok artırma/azaltma işlemleri doğrudan alanlar üzerinden değil, `Stock` sınıfının metotları üzerinden gerçekleştirilir.
- **Abstraction (Soyutlama):** `PaymentStrategy`, `CargoAdapter`, `OrderState` gibi yapılarla sistemin üst katmanlarının alt detaylardan (hangi ödeme yöntemi olduğu gibi) bağımsız çalışması sağlanmıştır.
- **Inheritance (Kalıtım):** `SimpleProduct` ve `CompositeProduct` sınıfları ortak bir `Product` yapısından türetilerek kod tekrarı engellenmiştir.
- **Polymorphism (Çok Biçimlilik):** Farklı ödeme yöntemleri veya kargo adapterleri aynı interface üzerinden polimorfik olarak tetiklenebilir.

## 7. SOLID Prensipleri

Sistem tasarımında SOLID prensiplerine sadık kalınmıştır:

- **Single Responsibility Principle (SRP):** Her sınıfın tek bir değişim sebebi vardır. Ödeme servisi sadece ödeme mantığına, kargo servisi sadece sevkiyat mantığına odaklanır.
- **Open/Closed Principle (OCP):** Sisteme yeni bir kargo firması veya ödeme yöntemi eklemek için mevcut kodda değişiklik yapmaya gerek yoktur; sadece ilgili interface'den yeni bir sınıf türetmek yeterlidir.
- **Liskov Substitution Principle (LSP):** Tüm ürün tipleri (Basit/Bileşik) üst sınıfın (`Product`) beklenen tüm davranışlarını eksiksiz yerine getirir.
- **Interface Segregation Principle (ISP):** Tek bir devasa interface yerine `PaymentStrategy`, `CargoAdapter`, `NotificationObserver` gibi küçük, amaca yönelik arayüzler kullanılmıştır.
- **Dependency Inversion Principle (DIP):** Servisler somut implementasyonlara değil, soyutlamalara (Interfaces/Repositories) bağımlıdır.

## 8. Kullanılan Tasarım Desenleri

| Tasarım Deseni | Kullanıldığı Yer | Amaç |
| :--- | :--- | :--- |
| **Factory Method** | `ProductFactory` | Ürün oluşturma karmaşıklığını gizlemek ve farklı ürün tiplerini (Basit/Bileşik) merkezi bir noktadan üretmek. |
| **State** | `OrderState` | Siparişin durum yönetimini (Pending, Approved, vb.) encapsulate ederek geçersiz durum geçişlerini (örn: Teslim edilmiş siparişi iptal etme) engellemek. |
| **Strategy** | `PaymentStrategy` | Kredi kartı, banka havalesi veya kripto gibi farklı ödeme yöntemlerini sisteme esnek bir şekilde dahil etmek. |
| **Adapter** | `CargoAdapter` | Aras, Yurtiçi gibi farklı kargo firmalarının kendine has API'lerini sistemin anladığı ortak bir dile çevirmek. |
| **Decorator** | `ShippingCostDecorator` | Temel kargo ücretine çalışma zamanında sigorta, hassas paket koruması gibi ek maliyetleri dinamik olarak eklemek. |
| **Observer** | `StockSubject` / `NotificationObserver` | Stok miktarı kritik eşiğin altına düştüğünde e-posta veya sistem içi bildirim mekanizmalarını otomatik olarak tetiklemek. |
| **Facade** | `OrderProcessFacade` | Sipariş oluşturma, ödeme alma ve stok güncelleme gibi birbiriyle bağlantılı işlemleri tek bir metot çağrısı ile basitleştirmek. |
| **Singleton** | `AuditLogger` | Sistemdeki kritik olayların loglanması için merkezi ve tek bir örnek üzerinden erişim sağlamak. (UserId ve Role bilgisini de saklar). |

## 9. Kritik İş Akışları

### 9.1 Sipariş Oluşturma Akışı
1. Kullanıcı frontend üzerinden ürünleri seçer.
2. `OrderController` isteği karşılar.
3. `OrderService` yeni bir sipariş başlatır ve başlangıç durumu olarak `PENDING` atar.
4. Toplam tutar ürün fiyatları üzerinden hesaplanır ve sipariş veritabanına kaydedilir.

### 9.2 Ödeme Akışı
1. `PaymentController` ödeme tipini ve tutarını alır.
2. `PaymentService` seçilen stratejiye göre ödemeyi gerçekleştirir.
3. Ödeme başarılıysa sipariş durumu `State Pattern` kullanılarak `APPROVED` seviyesine çekilir.

### 9.3 Kargo Akışı
1. `ShipmentController` sevkiyat isteğini alır.
2. `ShipmentService` ilgili `CargoAdapter` aracılığıyla kargo takip numarası alır.
3. `Decorator Pattern` ile sigorta gibi ek hizmetler varsa kargo ücreti güncellenir.
4. Sipariş durumu `SHIPPED` olarak güncellenir.

### 9.4 Facade Akışı
`OrderProcessFacade` kullanıldığında; sipariş oluşturma, ödeme alma, stok miktarını düşürme ve audit loglama işlemleri atomik bir şekilde tek bir işlem olarak yürütülür.

## 10. Test Süreci

Sistemin kararlılığı iki ana koldan test edilmiştir:

### Test Sonuçları
Tüm birim testler ve API testleri başarıyla tamamlanmıştır.
- **[Detaylı Test Raporu (03)](../docs/03-test-raporu.md)**

## 11. Frontend Arayüzü

Kullanıcı deneyimi için React ve Vite kullanılarak modern bir dashboard geliştirilmiştir.
- **Sayfalar:** Dashboard, Products, Stocks, Orders, Order Process, Shipments.
- **İletişim:** Axios kütüphanesi ile backend API'lerine bağlanılır. Görsel geri bildirimler (Status Badges, Alerts) ile süreçlerin takibi kolaylaştırılmıştır.

## 12. Çalıştırma Özeti

**Backend:**
```bash
docker compose up -d
cd backend
mvn spring-boot:run
```

**Frontend:**
```bash
cd frontend
npm install
npm run dev
```

- **Backend:** http://localhost:8080
- **Frontend:** http://localhost:5173

*Not: Windows ortamında dosya yolu hatalarını önlemek için proje yolunda Türkçe karakter kullanılmaması önerilir.*

## 13. Sonuç

Bu proje, bir yazılım sisteminin sadece kod yazmaktan ibaret olmadığını, doğru analiz ve tasarım süreçlerinin (OOAD) sistemin yaşam döngüsü için ne kadar kritik olduğunu göstermiştir. Katmanlı mimari, tasarım desenleri ve SOLID prensipleri sayesinde esnek, bakımı kolay ve kurumsal standartlara uygun bir lojistik yönetim sistemi başarıyla prototiplenmiştir. 

Sistem, hem teorik yazılım prensiplerini barındırması hem de çalışan bir ürün (Backend + Frontend + DB) sunması açısından akademik hedeflerine ulaşmıştır.
