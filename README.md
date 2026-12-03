# 📦 Inventario Spring Boot API

Este repositorio contiene una API REST de valorización y control de stock de inventario desarrollada utilizando **Spring Boot**. El proyecto implementa inyección de dependencias, controladores, entidades, servicios y cuenta con una suite completa de pruebas unitarias.

---

## 🛠️ Tecnologías Principales

*   **Java 17** & **Spring Boot 4.0.3**
*   **Spring Web MVC** (Endpoints RESTful)
*   **Lombok** (Productividad y código limpio)
*   **JUnit 5 & Mockito** (Pruebas unitarias y Mocking)
*   **JaCoCo** (Reporte de cobertura para SonarQube)
*   **Maven** (Gestión de construcción con Maven Wrapper)

---

## 🚀 Inicio Rápido de la API

### 1. Iniciar la Aplicación
**En Windows (PowerShell):**
```powershell
.\mvnw.cmd spring-boot:run
```
**En Unix / macOS:**
```bash
./mvnw spring-boot:run
```
La aplicación correrá en `http://localhost:8080`.

### 2. Ejecutar Pruebas
```bash
# En Windows
.\mvnw.cmd test

# En Unix
./mvnw test
```

---

## 🔌 Endpoints Disponibles

### `POST /valorizar`
Calcula el subtotal neto, descuento, total con IVA (19%) y clasifica el estado del stock.

**Body JSON de ejemplo:**
```json
{
  "nombre": "Teclado Mecanico",
  "precioUnitario": 45000.0,
  "cantidad": 4,
  "descuento": 10.0
}
```

### `GET /estado-stock?cantidad={n}`
Retorna la clasificación del stock (`SIN_STOCK`, `STOCK_CRITICO` o `STOCK_NORMAL`).
