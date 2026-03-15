# Biblioteca Digital - Aplicación Web Java

## Descripción
Aplicación web desarrollada en Java utilizando Servlets, JSP y el patrón MVC para gestionar una biblioteca digital.

El sistema permite:
- Login de usuario
- Listar libros
- Agregar libros
- Editar libros
- Eliminar libros

## Tecnologías utilizadas

- Java 21
- Maven
- JSP
- Servlets
- JSTL
- MySQL
- Apache Tomcat 9
- HTML y CSS

## Estructura del proyecto

El proyecto sigue el patrón MVC:

- model → clases del modelo (Libro, Usuario, Prestamo)
- dao → acceso a datos (LibroDAO, UsuarioDAO, PrestamoDAO)
- controller → servlets (LoginServlet, LibroServlet)
- view → páginas JSP

## Requisitos

Antes de ejecutar el proyecto se necesita tener instalado:

- Java JDK 21
- Apache Tomcat 9
- MySQL
- Maven

## Configuración de la base de datos

Crear una base de datos en MySQL llamada:

biblioteca

Crear la tabla de libros:

CREATE TABLE libro (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100),
    autor VARCHAR(100)
);

## Configuración de conexión

En el archivo DatabaseConnection.java configurar los datos de conexión:

private String url = "jdbc:mysql://localhost:3306/biblioteca";
private String user = "root";
private String password = "sole1989";

## Generar el archivo WAR

Ejecutar en la terminal:

mvn clean package

El archivo se generará en:

target/biblioteca-digital.war

## Despliegue en Tomcat

1. Iniciar Apache Tomcat
2. Abrir en el navegador:

http://localhost:8080/manager/html

3. Subir el archivo:

biblioteca-digital.war

4. Acceder a la aplicación:

http://localhost:8080/biblioteca-digital

## Funcionalidades del sistema

- Inicio de sesión de usuario
- Gestión de libros
- CRUD de libros
- Conexión a base de datos MySQL
- Uso del patrón MVC
- Uso de DAO para acceso a datos

