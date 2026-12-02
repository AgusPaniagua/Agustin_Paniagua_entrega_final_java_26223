# Sistema de Gestión de Artículos

## 📌 Descripción

Aplicación web desarrollada para la gestión y administración de artículos, categorías, proveedores y etiquetas.

El sistema permite administrar el inventario de productos, organizar la información mediante categorías y etiquetas, gestionar proveedores y controlar el estado de los artículos mediante bajas lógicas.

Cuenta con una interfaz gráfica que facilita las operaciones de administración y consulta de información.
## 🎥 Demostración del proyecto

En el siguiente video se presenta un recorrido por la aplicación, mostrando sus principales funcionalidades y el funcionamiento general del sistema.

▶️ **[Ver video de presentación del proyecto](https://drive.google.com/file/d/1unuAgNZcTzoiCm4lbbGk6zhfML6K4wLr/view?usp=sharing)**

## 🚀 Funcionalidades principales

### 📦 Gestión de artículos
- Visualización de artículos mediante tarjetas.
- Consulta de imágenes y detalles de cada producto.
- Registro de nuevos artículos.
- Edición de artículos existentes.
- Baja lógica de artículos.
- Visualización de artículos mediante tres listados:
  - **Todos:** muestra todos los artículos registrados.
  - **Activos:** muestra únicamente los artículos activos.
  - **Dados de baja:** muestra los artículos que fueron dados de baja.
- Validación de datos en los formularios.

### 🗂️ Gestión de categorías
- Visualización de categorías.
- Creación de nuevas categorías.
- Edición de categorías existentes.
- Eliminación de categorías.

### 🏭 Gestión de proveedores
- Visualización de proveedores registrados.
- Alta de nuevos proveedores.
- Edición de información de proveedores.
- Eliminación de proveedores.

### 🏷️ Gestión de etiquetas
- Visualización de etiquetas.
- Creación de nuevas etiquetas.
- Edición de etiquetas existentes.
- Eliminación de etiquetas.

## 🛠️ Tecnologías utilizadas

- **Java:** lenguaje de programación.
- **Spring Boot:** framework para el desarrollo del backend.
- **MySQL:** sistema de gestión de bases de datos.
- **MySQL Workbench:** herramienta para administrar y visualizar la base de datos.
- **HTML5:** estructura de las vistas.
- **CSS3:** diseño y estilos de la interfaz.
- **JavaScript:** interactividad del frontend.
- **Maven:** gestión de dependencias y construcción del proyecto.

## 💻 Instalación y ejecución

### Requisitos previos

- Java JDK.
- MySQL Server.
- MySQL Workbench (recomendado).
- Maven.

### Pasos para ejecutar el proyecto

1. Clonar el repositorio:

   ```bash
   git clone URL_DEL_REPOSITORIO
   ```

2. Ingresar a la carpeta del proyecto:

   ```bash
   cd NOMBRE_DEL_PROYECTO
   ```

3. Crear la base de datos en MySQL.

4. Configurar las credenciales y la conexión a la base de datos en el archivo `application.properties`.

5. Ejecutar la aplicación:

   ```bash
   mvn spring-boot:run
   ```

6. Abrir el navegador y acceder a:

   ```text
   http://localhost:8080
   ```

## 📂 Estructura del proyecto

El proyecto sigue una organización basada en Spring Boot, separando las responsabilidades de la aplicación y facilitando el mantenimiento y la ampliación de sus funcionalidades.

## 🎯 Objetivo del proyecto

Desarrollar una aplicación web que permita gestionar un inventario de artículos de manera organizada, facilitando el control de productos, proveedores, categorías y etiquetas, así como la administración de su estado dentro del sistema.

---

**Proyecto desarrollado utilizando Java, Spring Boot y MySQL.**
