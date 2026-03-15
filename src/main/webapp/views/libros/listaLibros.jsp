<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>

<title>Lista de Libros</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<div class="container">

<h2>Biblioteca Digital</h2>

<a href="${pageContext.request.contextPath}/logout">
<button>Cerrar sesión</button>
</a>

<br><br>

<a href="${pageContext.request.contextPath}/views/libros/agregarLibro.jsp">
<button>Agregar Libro</button>
</a>

<h3>Lista de Libros</h3>

<c:if test="${empty libros}">
<p>No hay libros disponibles</p>
</c:if>

<c:if test="${not empty libros}">

<table>

<tr>
<th>ID</th>
<th>Titulo</th>
<th>Autor</th>
<th>Acciones</th>
</tr>

<c:forEach var="libro" items="${libros}">

<tr>
<td>${libro.id}</td>
<td>${libro.titulo}</td>
<td>${libro.autor}</td>

<td>

<a href="${pageContext.request.contextPath}/libros?action=editar&id=${libro.id}">
<button>Editar</button>
</a>

<a href="${pageContext.request.contextPath}/libros?action=eliminar&id=${libro.id}">
<button>Eliminar</button>
</a>

</td>

</tr>

</c:forEach>

</table>

</c:if>

</div>

</body>
</html>