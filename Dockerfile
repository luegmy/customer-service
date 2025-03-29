FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Definir argumento para el nombre del JAR
ARG JAR_NAME

COPY target/${JAR_NAME} app-customer.jar
EXPOSE 8082
CMD ["java", "-jar", "app-customer.jar"]
