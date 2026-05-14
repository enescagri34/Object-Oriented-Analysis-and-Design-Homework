# Akıllı Tedarik ve Lojistik Yönetim Sistemi - Analiz Raporu

---

# 01 – Problem Tanımı

## 1. Projenin Amacı

Bu proje, Nesne Yönelimli Analiz ve Tasarım (OOAD) dersi kapsamında geliştirilen **Akıllı Tedarik ve Lojistik Yönetim Sistemi**'dir (Smart Supply Logistics Management System). Projenin temel hedefi, bir e-ticaret lojistik merkezinin tedarik zinciri süreçlerini uçtan uca yönetebilen, **ölçeklenebilir**, **sürdürülebilir** ve **test edilebilir** bir web uygulaması tasarlamak ve geliştirmektir.

Uygulama, yalnızca işlevsel bir yazılım ürünü ortaya koymayı değil; aynı zamanda yazılım mühendisliğinin temel ilkelerini uygulamalı olarak sergilemeyi amaçlamaktadır:

- **OOAD (Nesne Yönelimli Analiz ve Tasarım)** prensiplerine uygun modelleme
- **SOLID** ilkelerine sadık, düşük bağımlılıklı (loosely coupled) sınıf tasarımı
- **MVC** ve **katmanlı mimari** (Layered Architecture) ile sorumluluk ayrımı
- **Tasarım desenleri** (Factory Method, Builder, Adapter, Decorator, Facade, State, Strategy, Observer, Singleton) ile tekrar kullanılabilir ve genişletilebilir yapılar
- **Birim test** (JUnit 5, Mockito) ile doğrulanabilir iş kuralları

## 2. Problem Tanımı

Günümüz e-ticaret ekosisteminde lojistik merkezleri; ürün stoklaması, sipariş işleme, ödeme yönetimi, kargo takibi ve bildirim süreçleri gibi birbirine bağımlı pek çok operasyonu eş zamanlı olarak yürütmek zorundadır. Bu süreçlerin manuel veya birbirinden bağımsız sistemlerle yönetilmesi aşağıdaki sorunlara yol açmaktadır:

| Sorun Alanı | Açıklama |
|---|---|
| **Stok Tutarsızlığı** | Farklı kanallardan gelen siparişlerde stok miktarlarının senkronize edilememesi, aşırı satış veya gereksiz stok birikmesine neden olur. |
| **Sipariş Karmaşası** | Sipariş durumlarının (oluşturuldu, onaylandı, kargolandı, teslim edildi, iptal edildi) tutarlı biçimde izlenememesi müşteri memnuniyetini düşürür. |
| **Ödeme Takip Güçlüğü** | Ödeme durumlarının sipariş yaşam döngüsüyle entegre olmaması, mali raporlamada hatalara ve gecikmelere neden olur. |
| **Kargo Süreç Kopukluğu** | Kargo firmalarıyla entegrasyon eksikliği, gönderi durumlarının güncellenmemesine ve müşteri bilgilendirmesinin aksamasına yol açar. |
| **Yetkilendirme Eksiklikleri** | Farklı kullanıcı rollerinin (yönetici, depo personeli, müşteri) erişim düzeylerinin net tanımlanmaması güvenlik açıklarına neden olur. |
| **İzlenebilirlik Yetersizliği** | Sistem üzerinde gerçekleştirilen işlemlerin loglanmaması, hata tespitini ve denetim süreçlerini zorlaştırır. |

Bu sorunların kök nedeni, söz konusu iş süreçlerinin **bütünleşik, nesne yönelimli ve katmanlı bir mimari** ile yönetilmemesidir.

## 3. Sistem Kapsamı

Akıllı Tedarik ve Lojistik Yönetim Sistemi, aşağıdaki temel modülleri kapsayan bir web uygulaması olarak tasarlanmıştır:

### 3.1 Kapsam İçi Modüller

| Modül | Açıklama |
|---|---|
| **Ürün Yönetimi (Product)** | Ürün ekleme, güncelleme, silme ve listeleme işlemleri. Ürün bilgileri (ad, açıklama, fiyat, kategori, SKU) yönetimi. |
| **Stok Yönetimi (Stock)** | Depo bazında stok takibi, stok giriş/çıkış hareketleri, minimum stok seviyesi uyarıları ve stok raporlaması. |
| **Sipariş Yönetimi (Order)** | Sipariş oluşturma, durum takibi (PENDING → APPROVED → PREPARING → SHIPPED → DELIVERED / CANCELLED / RETURNED), sipariş geçmişi. |
| **Ödeme Yönetimi (Payment)** | Sipariş bazlı ödeme kaydı oluşturma, ödeme durumu takibi (beklemede, onaylandı, reddedildi, iade edildi), ödeme yöntemi yönetimi. |
| **Kargo Yönetimi (Shipping)** | Kargo oluşturma, takip numarası atama, kargo durumu güncelleme. Aras, Yurtiçi ve GlobalExpress gibi farklı kargo firmalarının API'leri Adapter Pattern ile ortak arayüze uyumlu hale getirilir. |
| **Kullanıcı ve Yetkilendirme (User & Auth)** | Kullanıcı kaydı, giriş, rol tabanlı erişim kontrolü (RBAC). Roller: Admin, Depo Personeli, Müşteri, Kurye, Satın Alma Birimi. |
| **Bildirim (Notification)** | Sipariş durumu değişikliklerinde, stok uyarılarında ve kargo güncellemelerinde kullanıcıya bildirim gönderme (e-posta, sistem içi bildirim). |
| **Loglama (Logging)** | Tüm kritik işlemlerin (sipariş, ödeme, stok hareketi) kayıt altına alınması. Cross-cutting concern olarak AOP veya interceptor ile uygulanması. |

### 3.2 Kapsam Dışı

- Gerçek ödeme ağ geçidi (payment gateway) entegrasyonu (simüle edilecektir)
- Gerçek kargo firması API entegrasyonu (Adapter Pattern ile soyutlanacak, mock implementasyon kullanılacaktır)
- Mobil uygulama geliştirme
- Çoklu dil (i18n) desteği
- Gerçek zamanlı (WebSocket) bildirim altyapısı (ilk aşamada)


### 3.3 Mimari İlkeler

Sistem tasarımında aşağıdaki mimari ilkelere bağlı kalınacaktır:

1. **Separation of Concerns (SoC)**: Her katman yalnızca kendi sorumluluğunu üstlenir.
2. **Single Responsibility Principle (SRP)**: Her sınıf yalnızca bir değişim nedenine sahiptir.
3. **Open/Closed Principle (OCP)**: Sistem yeni özellikler için genişletilmeye açık, mevcut kodda değişikliğe kapalı olmalıdır.
4. **Dependency Inversion Principle (DIP)**: Üst seviye modüller alt seviye modüllere değil, soyutlamalara bağlı olmalıdır.
5. **Interface Segregation Principle (ISP)**: İstemciler kullanmadıkları arayüzlere bağımlı olmamalıdır.
6. **Liskov Substitution Principle (LSP)**: Alt sınıflar, üst sınıfların yerine geçebilmelidir.
7. **Test Edilebilirlik**: İş kuralları birim testleri ile doğrulanabilir olmalıdır.



### 3.4 Teknoloji Yığını

```
┌─────────────────────────────────────────────┐
│              Frontend (React)               │
│         SPA – REST API üzerinden            │
├─────────────────────────────────────────────┤
│       Backend (Spring Boot 3.3.5 - Java 24) │  
│  Controller → Service → Repository → DB     │
│  MVC + Katmanlı Mimari + Design Patterns    │
├─────────────────────────────────────────────┤
│           PostgreSQL (Docker)               │
│         İlişkisel Veritabanı                │
└─────────────────────────────────────────────┘
```

---

# 02 – Gereksinimler

## 1. Fonksiyonel Gereksinimler

### 1.1 Kullanıcı ve Yetkilendirme (User & Auth)

| ID | Gereksinim | Öncelik |
|---|---|---|
| FR-U01 | Kullanıcılar e-posta ve şifre ile kayıt olabilmelidir. | Yüksek |
| FR-U02 | Kayıtlı kullanıcılar e-posta ve şifre ile giriş yapabilmelidir. | Yüksek |
| FR-U03 | Kullanıcılara **Admin**, **Depo Personeli**, **Müşteri**, **Kurye**, **Satın Alma Birimi** rollerinden biri atanabilmelidir. | Yüksek |
| FR-U04 | Admin tüm modüllere tam erişime sahip olmalıdır. | Yüksek |
| FR-U05 | Depo Personeli yalnızca stok ve sipariş hazırlama işlemlerine erişebilmelidir. | Yüksek |
| FR-U06 | Müşteri yalnızca kendi siparişlerini ve profilini görüntüleyebilmelidir. | Yüksek |
| FR-U07 | Kurye yalnızca kendisine atanan kargo teslimatlarını görüntüleyebilmeli ve durum güncelleyebilmelidir. | Yüksek |
| FR-U08 | Satın Alma Birimi stok eşik altına düştüğünde e-posta bildirimi almalıdır. | Orta |
| FR-U09 | JWT tabanlı kimlik doğrulama kullanılmalıdır. | Yüksek |
| FR-U10 | Kullanıcı profil bilgileri güncellenebilir olmalıdır. | Orta |

### 1.2 Ürün Yönetimi (Product)

| ID | Gereksinim | Öncelik |
|---|---|---|
| FR-P01 | Admin yeni ürün ekleyebilmelidir (ad, açıklama, fiyat, kategori, SKU). | Yüksek |
| FR-P02 | Admin mevcut ürün bilgilerini güncelleyebilmelidir. | Yüksek |
| FR-P03 | Admin ürünleri silebilmelidir (soft delete). | Yüksek |
| FR-P04 | Tüm kullanıcılar ürün listesini görüntüleyebilmelidir. | Yüksek |
| FR-P05 | Ürünler ad, kategori ve fiyat aralığına göre filtrelenebilmelidir. | Orta |
| FR-P06 | Her ürün benzersiz bir SKU koduna sahip olmalıdır. | Yüksek |

### 1.3 Stok Yönetimi (Stock)

| ID | Gereksinim | Öncelik |
|---|---|---|
| FR-S01 | Her ürün için mevcut stok miktarı takip edilebilmelidir. | Yüksek |
| FR-S02 | Depo Personeli veya Admin stok giriş işlemi yapabilmelidir. | Yüksek |
| FR-S03 | Sipariş onaylandığında stok otomatik düşürülmelidir. | Yüksek |
| FR-S04 | Sipariş iptalinde stok geri yüklenmelidir. | Yüksek |
| FR-S05 | Minimum stok seviyesi altında uyarı oluşturulmalıdır. | Orta |
| FR-S06 | Stok hareketleri tarihçe olarak kaydedilmelidir. | Orta |

### 1.4 Sipariş Yönetimi (Order)

| ID | Gereksinim | Öncelik |
|---|---|---|
| FR-O01 | Müşteri yeni sipariş oluşturabilmelidir. | Yüksek |
| FR-O02 | Her sipariş benzersiz bir sipariş numarasına sahip olmalıdır. | Yüksek |
| FR-O03 | Sipariş durumları: `PENDING → APPROVED → PREPARING → SHIPPED → DELIVERED`. Ek durumlar: `CANCELLED`, `RETURNED`. | Yüksek |
| FR-O04 | Sipariş yalnızca `PENDING` veya `APPROVED` durumunda iptal edilebilmelidir (`CANCELLED`). | Yüksek |
| FR-O05 | Müşteri kendi sipariş geçmişini görüntüleyebilmelidir. | Yüksek |
| FR-O06 | Admin tüm siparişleri listeleyebilmeli ve filtreleyebilmelidir. | Yüksek |
| FR-O07 | Sipariş oluşturulurken stok kontrolü yapılmalıdır. | Yüksek |
| FR-O08 | Sipariş toplam tutarı otomatik hesaplanmalıdır. | Yüksek |
| FR-O09 | `SHIPPED` durumundaki sipariş iptal edilemez; yalnızca `DELIVERED` veya `RETURNED` durumuna geçebilir. | Yüksek |
| FR-O10 | Ürün hatalı, hasarlı veya teslim edilemez durumdaysa `SHIPPED` → `RETURNED` geçişi mümkün olmalıdır. | Yüksek |

### 1.5 Ödeme Yönetimi (Payment)

| ID | Gereksinim | Öncelik |
|---|---|---|
| FR-PM01 | Onaylanan siparişler için ödeme kaydı oluşturulmalıdır. | Yüksek |
| FR-PM02 | Ödeme durumları: `PENDING → COMPLETED → FAILED → REFUNDED` | Yüksek |
| FR-PM03 | Farklı ödeme yöntemleri desteklenmelidir: **Kredi Kartı**, **Havale**. İleride **Kripto Ödeme** desteği eklenebilir olmalıdır (Strategy Pattern). | Orta |
| FR-PM04 | Ödeme başarılı olduğunda sipariş otomatik `APPROVED` durumuna geçmelidir. | Yüksek |
| FR-PM05 | Ödeme başarısız olduğunda sipariş `PENDING` durumunda kalmalı ve kullanıcıya bilgi verilmelidir. | Yüksek |

### 1.6 Kargo Yönetimi (Shipping)

| ID | Gereksinim | Öncelik |
|---|---|---|
| FR-SH01 | Hazırlanan siparişler için kargo kaydı oluşturulmalıdır. | Yüksek |
| FR-SH02 | Her kargoya benzersiz bir takip numarası atanmalıdır. | Yüksek |
| FR-SH03 | Kargo durumları: `PREPARING → SHIPPED → IN_TRANSIT → DELIVERED` | Yüksek |
| FR-SH04 | Müşteri kargo durumunu sorgulayabilmelidir. | Orta |
| FR-SH05 | Harici kargo API'leri (Aras, Yurtiçi, GlobalExpress) Adapter Pattern ile ortak arayüze uyumlu hale getirilmelidir. | Yüksek |
| FR-SH06 | Kargo durumu güncellendiğinde sipariş durumu da güncellenmelidir. | Yüksek |
| FR-SH07 | Kurye, kendisine atanan teslimatları görüntüleyebilmeli ve durumu güncelleyebilmelidir. | Yüksek |
| FR-SH08 | Kurye, hasar/teslim edilememe durumunda iade sürecini başlatabilmelidir. | Orta |

### 1.7 Bildirim (Notification)

| ID | Gereksinim | Öncelik |
|---|---|---|
| FR-N01 | Sipariş durumu değiştiğinde müşteriye bildirim gönderilmelidir. | Orta |
| FR-N02 | Stok uyarılarında Admin, Depo Personeli ve Satın Alma Birimine bildirim gönderilmelidir. | Orta |
| FR-N03 | Kargo güncellemelerinde müşteriye bildirim gönderilmelidir. | Orta |
| FR-N04 | E-posta veya sistem içi bildirim kanalları desteklenmelidir. | Düşük |

### 1.8 Loglama (Logging)

| ID | Gereksinim | Öncelik |
|---|---|---|
| FR-L01 | Sipariş işlemleri loglanmalıdır. | Yüksek |
| FR-L02 | Ödeme işlemleri loglanmalıdır. | Yüksek |
| FR-L03 | Stok hareketleri loglanmalıdır. | Orta |
| FR-L04 | Kullanıcı giriş/çıkış işlemleri loglanmalıdır. | Orta |
| FR-L05 | Loglar tarih, kullanıcı, işlem türü ve detay bilgilerini içermelidir. | Yüksek |

---

# 03 – Aktörler ve Kullanım Durumları

## 1. Aktörler

Sistem, farklı sorumluluk ve erişim seviyelerine sahip beş temel aktör (kullanıcı rolü) ile etkileşim halindedir.

### 1.1 Birincil Aktörler

| Aktör | Temel Sorumluluklar |
|---|---|
| **Admin** | Tam yetki, kullanıcı yönetimi, ürün yönetimi, raporlama, log görüntüleme. |
| **Depo Personeli** | Stok yönetimi, sipariş hazırlama, stok raporları. |
| **Müşteri** | Sipariş oluşturma, sipariş takibi, kargo sorgulama. |
| **Kurye** | Teslimat görüntüleme, durum güncelleme, iade başlatma. |
| **Satın Alma Birimi** | Stok eşik uyarısı e-posta bildirimi takibi. |

### 1.2 Harici Aktörler (Sistemler)

- **Kargo Firması API (Aras, Yurtiçi, GlobalExpress)**: Kargo gönderimi ve durum takibi.
- **E-posta Servisi**: Bildirim gönderimi.
- **Ödeme Sistemi**: Ödeme işlemleri (simüle).

---

## 2. Kullanım Durumları (Use Cases)

### 2.1 Öne Çıkan Kullanım Durumları

- **UC-M04: Sipariş Oluşturma:** Müşteri ürün seçer, stok kontrol edilir, sipariş PENDING durumunda oluşur.
- **UC-D04: Sipariş Hazırlama:** Depo personeli onaylı siparişi hazırlamaya başlar.
- **UC-K04: İade Süreci Başlatma:** Kurye hasar durumunda SHIPPED -> RETURNED geçişini yapar.
- **UC-A02: Ürün Ekleme:** Admin yeni ürün (Basit/Bileşik) tanımlar.

---

# 04 – İş Kuralları (Business Rules)

## 1. Genel İş Kuralları

- **BR-G02: Rol Tabanlı Erişim Kontrolü:** Her işlem, kullanıcının rolüne göre yetkilendirilir.
- **BR-L04: Merkezi Loglama:** Tüm kritik işlemler Singleton Pattern ile yönetilen merkezi logger üzerinden kaydedilir.

## 2. Sipariş ve Stok İş Kuralları

- **BR-O07: SHIPPED Durumu Kısıtı:** SHIPPED durumundaki sipariş iptal edilemez; yalnızca DELIVERED veya RETURNED durumuna geçebilir.
- **BR-S04: Minimum Stok Uyarısı:** Stok seviyesi eşiğin altına düştüğünde Observer Pattern ile ilgili birimlere bildirim gider.
- **BR-O09: Durum Geçiş Kuralı:** Sipariş durumu yalnızca tanımlı ve kurallı geçişlerle değişebilir (State Pattern).

---
