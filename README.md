# CodePolisRelationalLesson

> 🎓 Java əsaslı, müasır API arxitekturası ilə qurulmuş tətbiqətməsi

## 📋 Haqqında Layihə

Bu layihə, **relasional məlumat bazası**, **API dizayn nümunələri** və **server-tərəf məntiqinin** praktiki tətbiqini nümayiş etdirən comprehensive Java tətbiqətməsidir.

## 🛠️ İstifadə Olunan Texnologiyalar

### Backend
- **Java** - 100% Java ilə yazılmışdır
- **Spring Framework** - REST API inkişafı
- **JPA/Hibernate** - Verilənlər bazası əməliyyatları

### Əsas Komponentlər
- ✅ **ApiResponse** - Vahid API cavab strukturu
- ✅ **ErrorHandler** - Xəta idarəetməsi və istisna fəaliyyətləri
- ✅ **Pagination** - Böyük verilən dəstlərinin səhifələndirilməsi
- ✅ **Native Queries** - Xüsusi SQL sorğuları
- ✅ **JQuery Integration** - Frontend-Backend inteqrasiyası

## 📁 Layihə Strukturu

```
CodePolisRelationalLesson/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/codepolice/
│   │   │       ├── controller/      # REST Kontrollerləri
│   │   │       ├── service/         # Biznes Məntiqləri
│   │   │       ├── repository/      # Verilənlər Bazası Sorğuları
│   │   │       ├── entity/          # Entity Modellər
│   │   │       ├── dto/             # Data Transfer Objects
│   │   │       ├── exception/       # Xəta Sinifləri
│   │   │       └── util/            # Kömək Funksiyaları
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## 🚀 Başlama

### Tələblər
- Java 8 və ya daha yüksək versiya
- Maven 3.6+
- MySQL/PostgreSQL verilənlər bazası

### Quraşdırma

```bash
# Repositoriyanı klonlaşdırın
git clone https://github.com/AlizadeOrxan/CodePolisRelationalLesson.git

# Layihə direktoriyasına keçin
cd CodePolisRelationalLesson

# Asılılıqları yükləyin
mvn clean install

# Tətbiqəti işə salın
mvn spring-boot:run
```

### Verilənlər Bazası Quraşdırması

`application.properties` faylında əlaqə sətrlərini yapılandırın:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/codepolice
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

## 📚 Əsas Xüsusiyyətlər

### 1. **ApiResponse Strukturu**
Bütün API cavabları vahid formatda qaytarılır:
```json
{
  "success": true,
  "message": "Əməliyyat uğurlu oldu",
  "data": {...},
  "timestamp": "2026-04-10T12:00:00Z"
}
```

### 2. **Xəta İdarəetməsi**
- Global Exception Handler
- Xüsusi istisna sınıfları
- Detallı xəta messajları

### 3. **Səhifələndirmə**
```java
Page<User> users = userService.getUsers(pageNumber, pageSize);
```

### 4. **Native SQL Sorğuları**
```java
@Query(value = "SELECT * FROM users WHERE status = ?1", nativeQuery = true)
List<User> getActiveUsers(String status);
```

## 🔗 API Nöqtələri

| Metod | Endpoint | Təsvir |
|-------|----------|--------|
| GET | `/api/users` | Bütün istifadəçiləri əldə et |
| GET | `/api/users/{id}` | Bir istifadəçini əldə et |
| POST | `/api/users` | Yeni istifadəçi yaratdı |
| PUT | `/api/users/{id}` | İstifadəçini yenilə |
| DELETE | `/api/users/{id}` | İstifadəçini sil |

## 🧪 Test Etmə

```bash
# Testləri işə salın
mvn test

# Kod əhatə hesabatı
mvn jacoco:report
```

## 📝 Kodlaşdırma Standartları

- **Naming Convention**: camelCase dəyişənlər, PascalCase sınıfları
- **Javadoc**: Açıq metodlar üçün Javadoc təmin edin
- **Exception Handling**: Xüsusi Exception sınıfları istifadə edin

## 🐛 Problem Bildirmə

Bug tapmış olsanız, [GitHub Issues](https://github.com/AlizadeOrxan/CodePolisRelationalLesson/issues) bölümündə bildirin.

## 💡 Kontribüsiya Etmə

Layihəyə töhfə vermək istəyirsinizsə:

1. Repositoriyanı fork edin
2. Xüsusi branch yaratdı (`git checkout -b feature/AmazingFeature`)
3. Dəyişikliklərinizi commit edin (`git commit -m 'Add some AmazingFeature'`)
4. Branch-a push edin (`git push origin feature/AmazingFeature`)
5. Pull Request açın

## 📄 Lisenziya

Bu layihə MIT Lisenziyası altında paylanır. Daha çox detallar üçün [LICENSE](LICENSE) faylına baxın.

## 👨‍💻 Müəllif

**AlizadeOrxan**
- 🔗 GitHub: [@AlizadeOrxan](https://github.com/AlizadeOrxan)
- 📧 E-mail: [E-poçtunuzu buraya əlavə edin]

---

⭐ Layihə sənə faydalı olmuşsa, bir ulduz buraxmağı unutma!