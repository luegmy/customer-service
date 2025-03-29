# 🚀 Customer Service API

## 📌 Descripción
La **Customer Service API** es un servicio RESTful para la gestión de clientes. Actualmente en su versión **2.2.0**.

---  
## 📌 Versiones
🔹 **v1.0.0:** CRUD, Swagger, Clean Code, Flyway y pruebas unitarias.  
🔹 **v2.0.0:** Implementación de **JWT**.  
🔹 **v2.1.0:** Seguridad mejorada con **JWT Java**.  
🔹 **v2.2.0:** Implementación de **Config Server**, **Eureka** como Discovery, **API Gateway**.

🔜 **Próxima versión:** OAuth2, aplicar el patron estrategy para los tipos de autenticacion,  despliegue en **Azure DevOps** y **K3s**
, aunque ya se realizo se aplicara en esta nueva version.

---  
## 🌿 Ramas del Proyecto
Cada rama representa una tarea específica dentro del desarrollo del proyecto:  
🔹 `study/GAGE_M001_gestion_customer` → Implementación del CRUD de clientes.  
🔹 `study/GAGE_M004_securizar_customer` → Seguridad inicial en la API.  
🔹 `study/GAGE_M007_dockerizar_customer` → Contenerización con **Docker**.  
🔹 `study/GAGE_M008_documentar_customer` → Integración de **Swagger** para documentación.  
🔹 `study/GAGE_M009_securizar_oauth2` → Configuración inicial de **OAuth2**.  
🔹 `study/GAGE_M010_clean_code` → Aplicación de principios de **Clean Code**.  
🔹 `study/GAGE_M011_versionar_db` → Versionado de base de datos con **Flyway**.  
🔹 `study/GAGE_M012_securizar_jwt` → Implementación de **JWT** para autenticación.  
🔹 `study/GAGE_D001_entrega_continua` → Configuración de despliegue con **Jenkins**.

🔹 `study/GAGE_C002_configurar_discovery_client` → Configuración de **Config Server** y **Eureka** como Discovery.

---  
## 🛠️ Tecnologías Utilizadas
✅ **Java 17**  
✅ **Spring Boot 3.4.2** (Spring Web, Spring Data JPA, Spring Security, Spring Cloud)  
✅ **Maven**  
✅ **MySQL**  
✅ **Flyway** (versionado de base de datos)  
✅ **MapStruct** (mapeo de entidades y DTOs)  
✅ **Swagger (Springdoc OpenAPI)** (documentación de la API)  
✅ **Docker** (contenedorización)  
✅ **Jenkins** (CI)    
✅ **Azure DevOps** (CI/CD)    
✅ **K3s** (despliegue de aplicaciones)  
✅ **JUnit & Mockito** (pruebas unitarias)  
✅ **SpotBugs & PMD** (análisis de código estático y Clean Code)

---  
## 🏛️ Arquitectura

La arquitectura de la **Customer Service API** está basada en **microservicios** que se comunican entre sí para una mayor escalabilidad y flexibilidad. Los componentes principales son:

- **Customer Service:** Servicio que gestiona la información de los clientes.
- **Auth Service:** Servicio responsable de la autenticación mediante JWT.
- **API Gateway:** Enruta las solicitudes entrantes y realiza balanceo de carga entre los microservicios.
- **Config Service:** Servicio centralizado que gestiona la configuración compartida entre todos los microservicios.
- **Discovery Service (Eureka):** Facilita el descubrimiento de servicios, permitiendo que los microservicios se registren y encuentren entre sí.

### Flujo de Comunicación:
1. **API Gateway** realiza balanceo de carga y proporciona un punto único de entrada para los clientes. recibe las solicitudes externas y las enruta al microservicio correspondiente (por ejemplo, Customer Service).
2. Los microservicios se comunican entre sí usando **Eureka** para el descubrimiento y registro de servicios.
3. **Auth Service** maneja la generación de JWT para la autenticación y autorización de los usuarios.
4. La configuración de todos los microservicios está centralizada en **Config Service**, lo que garantiza que todos los servicios usen configuraciones consistentes.

### Características adicionales:
- **Escalabilidad:** Los microservicios pueden escalarse independientemente según la carga de trabajo.
- **Alta disponibilidad:** Los servicios pueden ser desplegados en múltiples instancias para mejorar la disponibilidad y resiliencia.
- **Seguridad:** El sistema utiliza **JWT** para asegurar que solo los usuarios autorizados puedan acceder a los recursos.


---  
## ⚙️ Instalación y Ejecución
### 🔹 Prerrequisitos
🔸 **Docker** instalado.  
🔸 **MySQL** configurado con la base de datos `bd_customer`.  
🔸 **JDK 17** y **Maven** instalados.  
🔸 **Jenkins** configurado para la integración continua (opcional).   
🔸 **Azure DevOps** configurado para la integración continua y despliegue continuo (opcional).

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
java -jar target/customer-service-2.2.0.jar  
```

---  
## 📖 Documentación de la API
📝 Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/api/customers/swagger-ui/index.html)

---  
## 📦 Despliegue con Docker
### 🔹 Construcción de la Imagen
```sh  
docker build -t jneyralo/customer-service:2.2.0 .  
```
### 🔹 Ejecutar con Docker
```sh  
docker run -d -p 8080:8080 --name customer-service jneyralo/customer-service:2.2.0  
```

---  
## 🔄 Pipeline de CI/CD
✔️ **Pruebas unitarias** con JUnit y Mockito.  
✔️ **Generación de la imagen Docker**.  
✔️ **Subida de la imagen a Docker Hub**.  
✔️ **Versionado del tag en Bitbucket**.    
✔️ **Despliegue de aplicaciones**.

---  
## ✅ Pruebas
Ejecutar pruebas unitarias:
```sh  
mvn test  
```

---  
## 🛤️ Roadmap
🟢 [ ] Implementar **OAuth2**.
🟢 [ ] Integración con **Kafka** para eventos de ordenes e inventario.

---  
## 📬 Contacto
👤 **Desarrollado por:** Jhonny Neyra López  
📧 Email: luegmy@gmail.com

---

