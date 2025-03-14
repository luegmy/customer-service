# Customer Service API #

### Descripción ###
La API Customer Service es un servicio RESTful que gestiona la información de los clientes. 
Actualmente, en su versión 2.0.0, requiere autenticación mediante JWT

### Tecnologías utilizadas ###

* Java 17
* Spring Boot 3.4.2
* Spring Web
* Spring Data JPA
* Spring Security
* JWT
* Maven 
* MySQL
* Flyway
* Mapstruct
* Docker
* Jenkins
* Swagger (Springdoc OpenAPI)

### Instalación y Ejecución ###
#### Prerrequisitos ####

* Tener instalado Docker
* Tener instalado MySQL 
* Tener JDK 17 y Maven instalados
* Tener clonado el servicio spring-security (https://bitbucket.org/luegmy/spring-security/src/develop/)

### Clonar el repositorio ###
```
git clone https://bitbucket.org/luegmy/customer-service.git
cd customer-service
```

### Configurar la base de datos ###
La API se encargará de crear la base de datos y las tablas necesarias.
Actualizar el archivo application.yml con los datos de conexión de MySQL:
```
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/bd_customer
    username: tu_usuario
    password: tu_password
```
### Construir la aplicación ###
```
mvn clean package -DskipTests
```

### Ejecutar la aplicación ###
```
java -jar target/customer-service-2.0.0.jar
```
### Documentación API ###
La API expone su documentación en Swagger:
* URL: http://localhost:8082/swagger-ui.html

### Despliegue con Docker ###
Construir la imagen Docker:
```
docker build -t jneyralo/customer-service:2.0.0 .
```
Subir la imagen a Docker Hub:
```
docker build -t jneyralo/customer-service:2.0.0 .
```

### Contacto ###
Desarrollado por Jhonny Neyra Lopez
Correo: luegmy@gmail.com

Este README se actualizará en futuras versiones para incluir autenticación y seguridad con Oauth 2.0.
