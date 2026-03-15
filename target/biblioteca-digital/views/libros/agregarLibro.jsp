<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>

<title>Agregar Libro</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<div class="container">

<h2>Agregar Nuevo Libro</h2>

<form action="${pageContext.request.contextPath}/libros" method="post">

<label>Titulo</label>
<br>
<input type="text" name="titulo" required>

<br><br>

<label>Autor</label>
<br>
<input type="text" name="autor" required>

<br><br>

<button type="submit">Guardar Libro</button>

</form>

<br>

<a href="${pageContext.request.contextPath}/libros">
<button>Volver a la lista</button>
</a>

</div>

</body>
</html>