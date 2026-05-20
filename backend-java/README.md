# SmartStock AI

Sistema inteligente de inventario para negocios, desarrollado con **Java Spring Boot**, **Angular** y **MySQL**.

SmartStock AI permite gestionar productos, registrar ventas, controlar stock, visualizar métricas empresariales, recibir recomendaciones inteligentes de reposición y consultar información mediante un asistente virtual tipo chatbot.

---

## Descripción del proyecto

SmartStock AI es una plataforma web orientada a pequeños y medianos negocios que necesitan controlar su inventario de manera más ordenada e inteligente.

El sistema permite registrar productos, controlar el stock disponible, registrar ventas, descontar inventario automáticamente y analizar el estado de los productos mediante un módulo inteligente que clasifica el riesgo de stock en:

- NORMAL
- MEDIO
- ALTO
- CRÍTICO

Además, cuenta con un asistente virtual que permite consultar información del inventario y ventas mediante preguntas como:

- ¿Cuántos productos tengo?
- ¿Cuánto vale mi inventario?
- ¿Qué productos debo reponer?
- ¿Cuánto se vendió en total?
- Dame un resumen del negocio.

---

## Tecnologías utilizadas

### Backend

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- MySQL
- Lombok
- Maven

### Frontend

- Angular
- TypeScript
- HTML
- CSS
- Bootstrap
- Bootstrap Icons

### Base de datos

- MySQL
- phpMyAdmin

### Herramientas

- Git
- GitHub
- VS Code
- XAMPP
- Postman / Thunder Client

---

## Funcionalidades principales

- Dashboard inteligente.
- Gestión de productos.
- Gestión de categorías.
- Registro de ventas.
- Descuento automático de stock.
- Historial de ventas.
- Recomendaciones inteligentes de reposición.
- Clasificación de productos por nivel de riesgo.
- Asistente virtual para consultas del inventario.
- Perfil de administrador.
- Modo claro y modo oscuro.
- Interfaz moderna y responsive.

---

## Módulos del sistema

### Dashboard

Muestra indicadores principales del negocio:

- Total de productos.
- Productos con stock normal.
- Productos con riesgo medio.
- Productos con riesgo alto.
- Productos críticos.
- Valor total del inventario.
- Cantidad recomendada de reposición.
- Mensaje general del estado del inventario.

### Productos

Permite visualizar los productos registrados con información como:

- Nombre.
- SKU.
- Categoría.
- Precio de compra.
- Precio de venta.
- Stock actual.
- Stock mínimo.
- Estado.

### Ventas

Permite registrar ventas desde la interfaz web:

- Seleccionar productos.
- Ingresar cantidades.
- Agregar productos al carrito.
- Calcular total.
- Registrar venta.
- Descontar stock automáticamente.

### Historial de ventas

Permite consultar las ventas registradas, mostrando:

- ID de venta.
- Fecha.
- Total.
- Estado.
- Observación.

### Recomendaciones IA

Analiza el inventario y muestra recomendaciones según el stock actual y stock mínimo.

Niveles de riesgo:

- NORMAL: stock suficiente.
- MEDIO: stock moderado.
- ALTO: stock bajo.
- CRÍTICO: producto agotado o en estado urgente.

### Asistente IA

Chatbot interno que responde preguntas sobre el sistema usando datos reales del inventario y ventas.

Ejemplos de consultas:

```text
¿Cuántos productos tengo?
¿Qué productos debo reponer?
¿Cuánto vale mi inventario?
¿Cuánto se vendió en total?
Dame un resumen del negocio.