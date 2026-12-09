# MD05_SS16_Ex04 — Thêm Metadata Custom vào Log JSON

## 1. Mục tiêu & Giải pháp
Bổ sung metadata ngữ cảnh nghiệp vụ vào mọi dòng log JSON bằng thẻ `<customFields>` của `LogstashEncoder` trong [`src/main/resources/logback-spring.xml`](./src/main/resources/logback-spring.xml):
```xml
<encoder class="net.logstash.logback.encoder.LogstashEncoder">
    <customFields>{"app_name":"order-service","env":"production"}</customFields>
</encoder>
```

## 2. Hướng dẫn chạy & Kiểm thử
```bash
# Chạy test kiểm chứng mọi dòng JSON đều có app_name và env
./gradlew test

# Chạy ứng dụng
./gradlew bootRun

# Gọi API nghiệp vụ tạo đơn hàng mẫu
curl http://localhost:8080/api/orders/test
```

## 3. Kết quả kiểm chứng thực tế
Mọi dòng log JSON đều chứa đầy đủ 2 trường `"app_name":"order-service"` và `"env":"production"`:

```json
{"@timestamp":"2026-12-09T09:40:55.8497249+07:00","@version":"1","message":"Order created successfully: orderId=ORD-2026-0001 amount=499000","logger_name":"com.example.ss16ex04.OrderLogController","thread_name":"Test worker","level":"INFO","level_value":20000,"app_name":"order-service","env":"production"}
```
