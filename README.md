# Spring Boot Junior + AI – Çalışma Alanı

Bu repo, 6 haftalık öğrenme planına uygun **modül bazlı** örnekler içerir. Her modül bağımsız çalışır.

## Önkoşullar
- JDK 21
- Maven 3.9+
- (Opsiyonel) Docker (PostgreSQL ve Jaeger için): `docker compose up -d`

## Modüller ve Hedefler
1. **01-core-basics**: Bean lifecycle, `ApplicationContext`, `BeanPostProcessor`.
2. **02-web-mvc**: Filter/Interceptor, `DispatcherServlet` akışı, global exception handling.
3. **03-data-jpa**: JPA entity/repo, N+1 farkındalığı, Postgres bağlantısı.
4. **04-observability**: Actuator, Micrometer/OTLP (Jaeger), trace & metrics.
5. **05-testing**: MockMvc, Testcontainers ile basit testler.
6. **06-resilience**: Basit yavaş servis simülasyonu (timeout/geri dönüş stratejileri örnekleri için zemin).

## Çalıştırma
```bash
# Sadece bir modülü çalıştırmak için
cd 02-web-mvc && mvn spring-boot:run
```

## AI ile çalışma önerileri
- Hata log'unu (stack trace) ve ilgili sınıfı AI'a verip, "Sebep? Çözüm?" diye sor.
- Test yazdırırken: Gereksinimi ve istenen davranışı kısa maddeler halinde ver.
- Performans deneyi: "Bu kodu profil et ve olası darboğazları listele" isteğiyle yönlendir.
