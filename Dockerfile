FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/customer-service-2.2.0.jar app-customer.jar
EXPOSE 8082
CMD ["java", "-jar", "app-customer.jar"]
