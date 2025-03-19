# Customer Service API #

### Descripción ###
La API Customer Service es un servicio RESTful que gestiona la información de los clientes. 
Actualmente, en su versión 2.1.0, requiere autenticación mediante JWT (mediante otra implmentacion)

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
```
git clone https://bitbucket.org/luegmy/spring-security.git
cd spring-security
git checkout tags release-v1.1.0
```

```
mvn clean package -DskipTests
```
```
java -jar target/security-2.1.0.jar
```

### Clonar el repositorio ###
```
git clone https://bitbucket.org/luegmy/customer-service.git
cd customer-service 
git checkout tags release-v2.1.0
```

### Configurar la base de datos ###
Instalar MySQL en tu sistema en Windows
- Descarga e instala MySQL Installer. https://dev.mysql.com/downloads/installer/
- Configura el servicio MySQL Server.  

Crear mediante docker-compose
```
services:
  db:
    image: mysql:8
    container_name: mysql-db
    restart: always
    environment:
      MYSQL_ROOT_PASSWORD: tu_password
    volumes:
      - mysql_data:/var/lib/mysql
    ports:
      - "3306:3306"
    networks:
      - mi_red_compartida
volumes:
  mysql_data:
    name: mysql_data
networks:
  mi_red_compartida:
    external: true
```
La API se encargará de crear la base de datos y las tablas necesarias, por el versionado de la bd con Flyway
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
java -jar target/customer-service-2.1.0.jar
```
### Documentación API ###
La API expone sus endpoints en su documentación en Swagger:
* URL: http://localhost:8082/swagger-ui.html

### Despliegue con Jenkins ###
Crear mediante docker-compose el Jenkins
```
services:
  jenkins:
    build: .
    container_name: jenkins
    restart: always
    user: root
    privileged: true
    ports:
      - "9090:8080"
      - "50000:50000"
    volumes:
      - jenkins_home:/var/jenkins_home
      - /var/run/docker.sock:/var/run/docker.sock
      - ./plugins.txt:/usr/share/jenkins/ref/plugins.txt
    environment:
      - JENKINS_OPTS="--prefix=/jenkins"
    entrypoint: >
      sh -c "jenkins-plugin-cli --plugin-file /usr/share/jenkins/ref/plugins.txt &&
             /usr/local/bin/jenkins.sh"
    networks:
      - jenkins_network

volumes:
  jenkins_home:

networks:
  jenkins_network:
```
En un archivo plugins.txt colocar los plugins necesarios:
```
git
blueocean
pipeline-stage-view
docker-plugin
job-dsl
workflow-aggregator
bitbucket
```


### Contacto ###
Desarrollado por Jhonny Neyra Lopez
Correo: luegmy@gmail.com

Este README se actualizará en futuras versiones para incluir autenticación y seguridad con Oauth 2.0.
