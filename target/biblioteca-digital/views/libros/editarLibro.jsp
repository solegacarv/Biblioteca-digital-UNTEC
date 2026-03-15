<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>

<title>Editar Libro</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<div class="container">

<h2>Editar Libro</h2>

<form action="${pageContext.request.contextPath}/libros" method="post">

<input type="hidden" name="id" value="${libro.id}">

<label>Titulo</label>
<br>
<input type="text" name="titulo" value="${libro.titulo}" required>

<br><br>

<label>Autor</label>
<br>
<input type="text" name="autor" value="${libro.autor}" required>

<br><br>

<button type="submit" name="action" value="actualizar">Actualizar Libro</button>

</form>

<br>

<a href="${pageContext.request.contextPath}/libros">
<button>Volver</button>
</a>

</div>

</body>
</html>