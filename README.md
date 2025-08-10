
# Spring Boot Task API (PostgreSQL)

## Türkçe
Bu depo, Spring Boot ile basit bir görev yönetimi API’si içerir. Amacım hızlı bir prototipin nasıl kurulacağını göstermek. Endpoint’ler sade tutuldu, veri modeli kasıtlı olarak basit. PostgreSQL bağlantısı için `application.properties` kullanılıyor ve Docker Compose dosyası yerel veritabanını başlatıyor.

### Özellikler
- Görev oluşturma, listeleme, güncelleme, silme
- Basit durum alanı: `OPEN`, `DONE`
- JPA Repository ile minimal veri erişimi

### Hızlı Başlangıç
1. Veritabanını başlatın:
   ```bash
   docker compose up -d
   ```
2. Uygulamayı çalıştırın:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Deneme:
   - GET `http://localhost:8080/api/tasks`
   - POST `{"title": "deneme", "description":"ilk iş"}`

### Notlar
- Üretim için migration aracı (Flyway/Liquibase) eklenmeli.
- Controller katmanında validasyon örnekleri kısıtlı tutuldu; gerçek uygulamada genişletmek gerekir.

---

## English
A small Spring Boot REST API for tracking tasks. The goal is to show a clean starting point rather than cover every case. PostgreSQL settings live in `application.properties`. Docker Compose starts a local database for development.

### Features
- Create, list, update, delete tasks
- Simple status: `OPEN`, `DONE`
- Minimal JPA repository

### Quick Start
1. Start the database:
   ```bash
   docker compose up -d
   ```
2. Run the app:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Try:
   - GET `http://localhost:8080/api/tasks`
   - POST `{"title":"test","description":"first item"}`

### Notes
- Add a migration tool (Flyway or Liquibase) for production.
- Validation in controllers is intentionally light for brevity.
