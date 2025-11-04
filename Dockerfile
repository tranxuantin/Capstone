# Sử dụng image base có Java runtime phù hợp (ở đây dùng JDK 17 Alpine)
FROM openjdk:17-jdk-alpine

# Thiết lập thư mục làm việc bên trong container
WORKDIR /app

# Sao chép file JAR sau khi build từ target vào container
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# Mở port ứng dụng (mặc định Spring Boot chạy 8080)
EXPOSE 8080

# Lệnh chạy ứng dụng
ENTRYPOINT ["java","-jar","/app/app.jar"]
