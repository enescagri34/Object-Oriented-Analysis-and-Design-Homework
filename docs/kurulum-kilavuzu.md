# Proje Çalıştırma Rehberi

Bu rehber, Smart Supply Logistics Management System projesini Windows ortamında hızlıca nasıl çalıştıracağınızı açıklar.

## 1. Proje Yapısı

Proje dosyaları şu şekilde organize edilmiştir:
- `smart-supply-logistics/`: Uygulama kaynak kodları (Backend & Frontend).
- `docs/`: Analiz, tasarım, test raporları ve UML diyagramları.

## 2. Çalıştırma Talimatları (Manuel)

Sistemi çalıştırmak için aşağıdaki adımları sırasıyla uygulayın:

### 2.1 Backend (Spring Boot)
1. `smart-supply-logistics/backend` dizinine gidin.
2. Maven ile projeyi derleyin ve çalıştırın:
   ```bash
   mvn spring-boot:run
   ```
   *Not: Eğer Docker kurulu değilse sistem otomatik olarak H2 Bellek İçi Veritabanı (Demo Modu) ile açılacaktır.*

### 2.2 Frontend (React)
1. `smart-supply-logistics/frontend` dizinine gidin.
2. Bağımlılıkları yükleyin ve geliştirme sunucusunu başlatın:
   ```bash
   npm install
   npm run dev
   ```

## 3. Demo Giriş Bilgileri (RBAC)

Sisteme giriş yapmak için aşağıdaki hesapları kullanabilirsiniz:

| Rol | E-posta | Şifre |
| :--- | :--- | :--- |
| **Admin** | admin@smart.com | 123456 |
| **Müşteri** | customer@smart.com | 123456 |
| **Depo Personeli** | warehouse@smart.com | 123456 |
| **Kurye** | courier@smart.com | 123456 |
| **Satın Alma** | procurement@smart.com | 123456 |

## 4. Adresler

- **Frontend UI**: [http://localhost:5173](http://localhost:5173)
- **Backend API**: [http://localhost:8080/api](http://localhost:8080/api)
- **H2 Console**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console) (JDBC URL: `jdbc:h2:mem:smartlogistics`)

## 5. Önemli Notlar

- **Türkçe Karakter**: Proje yolunda Türkçe karakter bulunmamalıdır.
- **Durdurma**: İşlemi bitirmek için `stop-all.bat` dosyasını çalıştırın. isterseniz:
  - Backend: `mvn clean package -DskipTests`
  - Frontend: `npm run build`
