# 🚀 Customer Service API

## 📌 Descripción
La **Customer Service API** es un servicio RESTful para la gestión de clientes. Actualmente en su versión **2.1.0**, cuenta con seguridad implementada mediante **JWT Java**.

---  
## 📌 Versiones
🔹 **v1.0.0:** CRUD, Swagger, Clean Code, Flyway y pruebas unitarias.  
🔹 **v2.0.0:** Implementación de **JWT**.  
🔹 **v2.1.0:** Seguridad mejorada con **JWT Java**.  
🔜 **Próxima versión:** OAuth2, Config Server, despliegue en **Azure DevOps** y **K3s**.

---  
## 🌿 Ramas del Proyecto
Cada rama representa una tarea específica dentro del desarrollo del proyecto:  
🔹 `study/GAGE_M001_gestion_customer` → Implementación del CRUD de clientes.  
🔹 `study/GAGE_M004_securizar_customer` → Seguridad inicial en la API.  
🔹 `study/GAGE_M007_dockerizar_customer` → Contenerización con **Docker**.  
🔹 `study/GAGE_M008_documentar_customer` → Integración de **Swagger** para documentación.  
🔹 `study/GAGE_M009_securizar_oauth2` → Configuración de **OAuth2**.  
🔹 `study/GAGE_M010_clean_code` → Aplicación de principios de **Clean Code**.  
🔹 `study/GAGE_M011_versionar_db` → Versionado de base de datos con **Flyway**.  
🔹 `study/GAGE_M012_securizar_jwt` → Implementación de **JWT** para autenticación.  
🔹 `study/GAGE_D001_entrega_continua` → Configuración de despliegue con **Jenkins**.

---  
## 🛠️ Tecnologías Utilizadas
✅ **Java 17**  
✅ **Spring Boot 3.4.2** (Spring Web, Spring Data JPA, Spring Security)  
✅ **Maven**  
✅ **MySQL**  
✅ **Flyway** (versionado de base de datos)  
✅ **MapStruct** (mapeo de entidades y DTOs)  
✅ **Swagger (Springdoc OpenAPI)** (documentación de la API)  
✅ **Docker** (contenedorización)  
✅ **Jenkins** (CI/CD)  
✅ **JUnit & Mockito** (pruebas unitarias)  
✅ **SpotBugs & PMD** (análisis de código estático y Clean Code)

---  
## 🏛️ Arquitectura
📌 **Controller:** Expone los endpoints REST.  
📌 **Service:** Contiene la lógica de negocio.  
📌 **Repository:** Acceso a datos mediante Spring Data JPA.  
📌 **DTO & Mapper:** Uso de MapStruct para transformar entidades.  
📌 **Configuración:** Manejo de propiedades y beans de Spring.

---  
## ⚙️ Instalación y Ejecución
### 🔹 Prerrequisitos
🔸 **Docker** instalado.  
🔸 **MySQL** configurado con la base de datos `bd_customer`.  
🔸 **JDK 17** y **Maven** instalados.  
🔸 **Jenkins** configurado para la integración continua (opcional).

### 🔹 Clonar el Repositorio
```sh  
git clone https://bitbucket.org/luegmy/customer-service.git  
cd customer-service  
```

### 🔹 Configuración de la Base de Datos
Crear la base de datos en MySQL:
```sql  
CREATE DATABASE bd_customer;  
```
Actualizar `application.yml`:
```yaml  
spring:  
  datasource:  
    url: jdbc:mysql://localhost:3306/bd_customer  
    username: root  
    password: tu_password  
```

### 🔹 Construcción y Ejecución
#### 🏗️ Compilar la Aplicación
```sh  
mvn clean package -DskipTests  
```
#### 🚀 Ejecutar la Aplicación
```sh  
java -jar target/customer-service-2.1.0.jar  
```

---  
## 📖 Documentación de la API
📝 Swagger UI: [http://localhost:8082/swagger-ui.html](http://localhost:8082/swagger-ui.html)

---  
## 📦 Despliegue con Docker
### 🔹 Construcción de la Imagen
```sh  
docker build -t jneyralo/customer-service:2.1.0 .  
```
### 🔹 Ejecutar con Docker
```sh  
docker run -d -p 8082:8082 --name customer-service jneyralo/customer-service:2.1.0  
```
### 🔹 Uso de Docker Compose
```sh  
docker-compose up -d  
```

---  
## 🔄 Pipeline de CI/CD
✔️ **Pruebas unitarias** con JUnit y Mockito.  
✔️ **Generación de la imagen Docker**.  
✔️ **Subida de la imagen a Docker Hub**.  
✔️ **Versionado del tag en Bitbucket**.

---  
## ✅ Pruebas
Ejecutar pruebas unitarias:
```sh  
mvn test  
```

---  
## 🛤️ Roadmap
🟢 [ ] Implementar **OAuth2** y **Config Server**.  
🟢 [ ] Despliegue en **Azure DevOps**.  
🟢 [ ] Despliegue en **K3s** (simulación de Kubernetes).  
🟢 [ ] Integración con **Kafka** para eventos de clientes.

---  
## 📬 Contacto
👤 **Desarrollado por:** Jhonny Neyra López  
📧 Email: luegmy@gmail.com

---

