# 1. Tìm một hệ điều hành Linux mini có cài sẵn Java 21 (chỉ dùng JRE cho nhẹ)
FROM eclipse-temurin:21-jre-alpine

# 2. Khai báo thư mục làm việc bên trong container
WORKDIR /app

# 3. Chép file .jar từ máy thật vào thư mục /app trong container, và đổi tên cho ngắn gọn thành app.jar
COPY target/*.jar app.jar

# 4. Báo cho Docker biết app này sẽ chạy ở cổng 8080
EXPOSE 8080

# 5. Lệnh cuối cùng để khởi động ứng dụng với giới hạn RAM (Quan trọng cho máy 1GB)
ENTRYPOINT ["java", "-Xms256m", "-Xmx512m", "-jar", "app.jar"]