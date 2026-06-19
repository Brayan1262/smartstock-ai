# 📦 SmartStock AI

<div align="center">
  <p><strong>Plataforma Inteligente de Gestión de Inventarios y Almacenes</strong></p>
  <p>Una solución Full-Stack moderna construida con Angular 17 en el frontend y Spring Boot 3 con Java 21 en el backend, ofreciendo seguridad, persistencia robusta en MySQL y una experiencia de usuario fluida.</p>

  ![Java](https://img.shields.io/badge/JAVA-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
  ![Spring Boot](https://img.shields.io/badge/SPRING_BOOT-3.5-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
  ![MySQL](https://img.shields.io/badge/MYSQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
  ![Angular](https://img.shields.io/badge/ANGULAR-17-DD0031?style=for-the-badge&logo=angular&logoColor=white)
  ![Bootstrap](https://img.shields.io/badge/BOOTSTRAP-5-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white)
</div>

---

## 📋 Tabla de Contenidos

- [Acerca del Proyecto](#-acerca-del-proyecto)
- [Arquitectura y Estructura](#%EF%B8%8F-arquitectura-y-estructura)
- [Stack Tecnológico](#%EF%B8%8F-stack-tecnológico)
- [Guía de Instalación y Despliegue Local](#%EF%B8%8F-guía-de-instalación-y-despliegue-local)
  - [1. Backend (Spring Boot)](#1-backend-spring-boot)
  - [2. Frontend (Angular)](#2-frontend-angular)
- [Autor](#-autor)

---

## 🚀 Acerca del Proyecto

**SmartStock AI** es un sistema integral diseñado para modernizar y optimizar la gestión de inventarios. Su arquitectura distribuida divide claramente las responsabilidades entre una interfaz de usuario dinámica (Frontend) y una API robusta y segura (Backend). 

---

## 🏗️ Arquitectura y Estructura

El repositorio está organizado en un formato monorepo para facilitar el desarrollo concurrente de ambas capas:

```text
smartstock-ai-final/
├── backend-java/       # ☕ API REST (Spring Boot, Spring Security, JPA, MySQL)
└── frontend/           # 🅰️ Cliente Web (Angular 17, Bootstrap 5)
```

Cada directorio contiene su propio ecosistema de dependencias y scripts de ejecución.

---

## 🛠️ Stack Tecnológico

### Backend (`/backend-java`)
- **Lenguaje:** Java 21
- **Framework:** Spring Boot 3.5.x
- **Seguridad:** Spring Security
- **Persistencia:** Spring Data JPA / Hibernate
- **Base de Datos:** MySQL
- **Herramientas Adicionales:** Lombok, Maven

### Frontend (`/frontend`)
- **Framework:** Angular 17
- **Lenguaje:** TypeScript
- **Estilos y UI:** Bootstrap 5, Bootstrap Icons
- **Manejo de Estados/Reactividad:** RxJS
- **Empaquetador:** Angular CLI

---

## ⚙️ Guía de Instalación y Despliegue Local

### Prerrequisitos Globales
- [Java Development Kit (JDK) 21](https://adoptium.net/)
- [Node.js](https://nodejs.org/) (v18 o superior) y npm
- [MySQL Server](https://dev.mysql.com/downloads/mysql/) corriendo localmente o en Docker.
- [Angular CLI](https://angular.io/cli) instalado globalmente (`npm install -g @angular/cli`).

---

### 1. Backend (Spring Boot)

1. **Configurar la Base de Datos:**
   Asegúrate de crear una base de datos en MySQL y ajusta las credenciales en el archivo `application.properties` o `application.yml` dentro de `backend-java/src/main/resources/`.

2. **Compilar y Ejecutar:**
   Abre una terminal en el directorio `backend-java`:
   ```bash
   cd backend-java
   
   # Compilar e instalar dependencias usando Maven Wrapper
   ./mvnw clean install
   
   # Iniciar el servidor (por defecto en el puerto 8080)
   ./mvnw spring-boot:run
   ```
   *Nota en Windows: Usa `mvnw.cmd` en lugar de `./mvnw`.*

### 2. Frontend (Angular)

1. **Instalar Dependencias:**
   Abre una terminal separada en el directorio `frontend`:
   ```bash
   cd frontend
   npm install
   ```

2. **Servir la Aplicación:**
   ```bash
   # Inicia el servidor de desarrollo en http://localhost:4200
   npm start
   ```

> 💡 *Una vez levantados ambos servicios, la aplicación web podrá comunicarse con la API de forma nativa.*

---

## 👨‍💻 Autor

**Brayan Jair Chavez Oscor**
*Ingeniería de Software / Desarrollo Full-Stack*

[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Brayan1262)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/brayan-chavez-218088334/)
[![Portfolio](https://img.shields.io/badge/Portfolio-000000?style=for-the-badge&logo=web&logoColor=white)](https://brayan1262.github.io/portafolio-brayan/)
