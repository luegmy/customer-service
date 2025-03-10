# Customer Service API #

### Descripción ###
La API Customer Service es un servicio RESTful que gestiona la información de los clientes. 
Actualmente, en su versión 1.0.0, no requiere autenticación. En versiones futuras, 
se agregará seguridad y autenticación.

### Tecnologías utilizadas ###

* Java 17
* Spring Boot 3.4.2
* Spring Web
* Spring Data JPA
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
* Tener configurado MySQL con la base de datos bd_customer creada
* Tener JDK 17 y Maven instalados

### Clonar el repositorio ###
```
git clone https://bitbucket.org/luegmy/customer-service.git
cd customer-service
```

### Configurar la base de datos ###
Se debe crear manualmente la base de datos bd_customer en MySQL. La API se encargará de crear las tablas necesarias.
Actualizar el archivo application.yml con los datos de conexión de MySQL:
```
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/bd_customer
    username: root
    password: tu_password
```
### Construir la aplicación ###
```
mvn clean package -DskipTests
```

### Ejecutar la aplicación ###
```
java -jar target/customer-service-1.0.0.jar
```
### Documentación API ###
La API expone su documentación en Swagger:
* URL: http://localhost:8082/swagger-ui.html

### Despliegue con Docker ###
Construir la imagen Docker:
```
docker build -t jneyralo/customer-service:1.0.0 .
```
Subir la imagen a Docker Hub:
```
docker build -t jneyralo/customer-service:1.0.0 .
```

### Contacto ###
Desarrollado por Jhonny Neyra Lopez
Correo: luegmy@gmail.com

Este README se actualizará en futuras versiones para incluir autenticación y seguridad.
