# Smart Supply Logistics Management System

Nesne Yönelimli Analiz ve Tasarım dersi kapsamında geliştirilen **Smart Supply Logistics Management System**, modern lojistik ve tedarik zinciri süreçlerini dijitalleştiren kapsamlı bir yönetim sistemidir.

## 1. Proje Hakkında
- **Amaç:** Projenin temel amacı, bir işletmenin tedarikten teslimata kadar olan tüm operasyonel süreçlerini merkezi bir sistem üzerinden yönetmektir.
- **Kapsam:** Sistem; ürün kataloğu yönetimi, stok takibi, sipariş işleme, ödeme sistemleri ve kargo sevkiyat süreçlerini uçtan uca yönetir.
- **Tasarım Yaklaşımı:** Proje, Nesne Yönelimli Analiz ve Tasarım (OOAD) prensipleri, SOLID ilkeleri ve temiz kod standartları gözetilerek geliştirilmiştir.
- **Uygulama:** Teorik tasarım desenleri (Design Patterns), sistemin esnekliğini ve genişletilebilirliğini artırmak amacıyla gerçek kod senaryoları üzerinde uygulanmıştır.

## 2. Proje Raporları (Hızlı Erişim)
Akademik değerlendirme için gerekli tüm dokümantasyon tek bir dosyada toplanmıştır:
- 📑 **[01. Analiz Raporu](../docs/01-analiz-raporu.md):** Gereksinimler, Aktörler ve İş Kuralları.
- 📑 **[02. Tasarım Raporu](../docs/02-tasarim-raporu.md):** Mimari, SOLID ve Tasarım Desenleri Tablosu.
- 📑 **[03. Test Raporu](../docs/03-test-raporu.md):** Birim Testler ve API Testleri.
- 📑 **[04. Final Proje Raporu](../docs/04-final-raporu.md):** Proje özeti ve sonuçlar.

## 2. Kullanılan Teknolojiler

### Backend
- **Java 24:** Modern Java özellikleri ve performans iyileştirmeleri.
- **Spring Boot 3.3.5:** Hızlı uygulama geliştirme ve bağımlılık yönetimi.
- **Spring Data JPA:** Veritabanı etkileşimi ve ORM çözümleri.
- **PostgreSQL:** İlişkisel veritabanı yönetimi.
- **Maven:** Proje yapılandırma ve derleme aracı.
- **Docker:** Veritabanı ve çevre yönetimi.

### Frontend
- **React:** Bileşen tabanlı kullanıcı arayüzü.
- **Vite:** Hızlı geliştirme ortamı ve derleme aracı.
- **Axios:** HTTP istemcisi ve API iletişimi.
- **Vanilla CSS:** Modern bileşen yapısı ve kurumsal tasarım sistemi.

### Test
- **JUnit 5:** Birim testleri ve entegrasyon testleri.
- **Mockito:** Servis katmanı için nesne taklit etme.
- **Postman:** REST API testleri ve dokümantasyonu.

## 3. Proje Modülleri
- **User / Role / Permission:** RBAC (Role Based Access Control) tabanlı yetkilendirme sistemi.
- **Product:** Basit ve kompozit ürün yönetimi.
- **Stock:** Kritik eşik takipli ve bildirim destekli stok yönetimi.
- **Notification:** Kullanıcılara ve sistem birimlerine yönelik bilgilendirme sistemi.
- **Order:** Sipariş yaşam döngüsü ve durum yönetimi.
- **Payment:** Çoklu ödeme yöntemi desteği.
- **Shipment:** Kargo entegrasyonu ve sevkiyat takibi.
- **Audit Log:** Sistem üzerindeki kritik işlemlerin tarihçesi.
- **Frontend Demo UI:** Tüm süreçlerin izlenebildiği modern dashboard.

## 4. Kullanılan Tasarım Desenleri

| Tasarım Deseni | Kullanıldığı Yer | Açıklama |
| :--- | :--- | :--- |
| **Factory Method** | `ProductFactory` | SimpleProduct ve CompositeProduct nesnelerinin merkezi oluşturulması. |
| **State** | `OrderState` | Siparişin PENDING -> APPROVED -> PREPARING gibi durum geçişlerinin yönetimi. |
| **Strategy** | `PaymentStrategy` | Kredi kartı, havale ve kripto ödeme yöntemlerinin dinamik seçimi. |
| **Adapter** | `CargoAdapter` | Farklı kargo firması API'lerinin (Aras, MNG vb.) ortak arayüzden yönetilmesi. |
| **Decorator** | `ShippingCostDecorator` | Temel kargo ücretine sigorta, hassas paket gibi hizmetlerin dinamik eklenmesi. |
| **Observer** | `StockSubject` / `NotificationObserver` | Stok kritik seviyeye düştüğünde sistem birimlerine otomatik bildirim gönderilmesi. |
| **Facade** | `OrderProcessFacade` | Sipariş oluşturma, ödeme ve stok güncelleme işlemlerinin tek bir çağrı ile yönetilmesi. |
| **Singleton** | `AuditLogger` | Sistem genelinde merkezi ve tek bir loglama biriminin kullanılması (Spring Bean). |

## 5. Mimari Yapı

Uygulama katmanlı bir mimari (Layered Architecture) üzerine inşa edilmiştir:

- **Controller:** HTTP isteklerinin karşılandığı ve yanıtların döndürüldüğü REST katmanı.
- **Service:** İş kurallarının (Business Logic) uygulandığı katman.
- **Repository:** Veritabanı CRUD işlemlerinin yönetildiği veri erişim katmanı.
- **Domain:** Veritabanı tablolarını temsil eden Entity sınıfları.
- **DTO (Data Transfer Object):** Katmanlar arası veri taşıma nesneleri (Request/Response).
- **Patterns:** Factory, Strategy, Adapter, State gibi desenlerin bulunduğu özel paketler.
- **Frontend:** `pages` (sayfalar), `components` (ortak bileşenler) ve `api` (servis çağrıları) yapısı.

## 6. Kurulum ve Çalıştırma

### Ön Koşullar
- **Java 24** veya üstü
- Maven 3.8+
- Node.js (v18+)
- npm
- Docker Desktop (Opsiyonel: PostgreSQL modu için gereklidir. Docker yoksa sistem otomatik olarak H2 Demo modunda başlar.)

### ⚠️ Önemli Not (Windows)
Proje klasör yolunda Türkçe karakter bulunması (Örn: `Ç`, `ğ`, `ı`, `ö`, `ş`, `ü`) derleme hatalarına yol açabilir. 
- **Önerilen Yol:** `C:\Projects\smart-supply-logistics`
- **Sorunlu Yol Örneği:** `C:\Users\enesc\Desktop\Nesne Yönelimli Analiz ve Tasarım PROJESİ\smart-supply-logistics`

## 7. Kurulum ve Çalıştırma

Sistem varsayılan olarak **H2 Bellek İçi Veritabanı (Zero-Config)** modunda açılır. Bu sayede herhangi bir veritabanı kurulumu (Docker vb.) gerekmeden doğrudan çalıştırılabilir.

### 7.1 Backend (H2 / PostgreSQL)
Varsayılan olarak H2 kullanılır. Eğer PostgreSQL kullanmak isterseniz `application.properties` içindeki `spring.profiles.active=demo` satırını silebilir veya değiştirebilirsiniz.

```bash
cd backend
mvn spring-boot:run
```

### 7.2 Frontend
```bash
cd frontend
npm install
npm run dev
```

### 7.3 Docker & PostgreSQL (Opsiyonel)
Kalıcı veritabanı kullanmak isterseniz:
```bash
docker compose up -d
```

**Sağlık Kontrolü (Health Check):**
[http://localhost:8080/api/health](http://localhost:8080/api/health)

**Frontend Adresi:**
[http://localhost:5173](http://localhost:5173)

## 10. Demo Akışı

Sistemi test etmek için aşağıdaki adımları izleyebilirsiniz:
1. **Products** sayfasından mevcut ürünleri listeleyin.
2. **Stocks** sayfasından bir ürünün stok miktarını sorgulayın.
3. **Orders** sayfasından yeni bir sipariş JSON verisi ile oluşturun.
4. **Payments** (veya sipariş akışı) ile ödemeyi gerçekleştirin.
5. Siparişi **Hazırlamaya Al** butonu ile işleme koyun.
6. **Shipments** sayfasından kargo kaydı oluşturun ve ücret detaylarını görün.
7. Kargo kaydını **Teslim Edildi** olarak işaretleyin.
8. Teslim edilmiş bir siparişi iptal etmeyi deneyerek sistemdeki kural motorunun hata mesajını görün.
9. **Order Process** sayfasından Facade endpoint'ini kullanarak tek tıkla süreci tamamlayın.

### Test Sonuçları
Tüm birim testler ve API testleri başarıyla tamamlanmıştır.
- **[Detaylı Test Raporu (Unified)](../docs/test-report.md)**

## 12. Önemli Endpointler

| Method | Endpoint | Açıklama |
| :--- | :--- | :--- |
| GET | `/api/health` | Sistem sağlık durumu |
| GET | `/api/products` | Tüm ürünleri listeler |
| GET | `/api/stocks/product/{productId}` | Ürün stok bilgisi |
| POST | `/api/orders` | Yeni sipariş oluşturur |
| POST | `/api/payments/pay` | Ödeme işlemi gerçekleştirir |
| PUT | `/api/orders/{id}/start-preparing` | Siparişi hazırlama aşamasına alır |
| POST | `/api/shipments` | Kargo kaydı oluşturur |
| PUT | `/api/shipments/{id}/delivered` | Kargoyu teslim edildi işaretler |
| POST | `/api/order-process/create-and-pay` | Facade: Tek adımda sipariş ve ödeme |

## 13. Proje Durumu
- ✅ **Backend:** Tüm servisler çalışır durumda.
- ✅ **Frontend:** Modern demo arayüzü tamamlandı.
- ✅ **Veritabanı:** PostgreSQL Docker ortamında sorunsuz çalışıyor.
- ✅ **API Testleri:** Tüm endpointler Postman ile doğrulandı.
- ✅ **Unit Testler:** Kritik iş mantığı testleri başarıyla tamamlandı.

## 14. Notlar
- Bu proje bir eğitim çalışması olup akademik amaçlarla geliştirilmiştir.
- Sistemdeki ödeme, e-posta ve kargo entegrasyonları simüle edilmiş (mock) yapılardır.
- Projenin odak noktası esnek nesne yönelimli tasarım ve yazılım mimarisi uygulamalarıdır.
