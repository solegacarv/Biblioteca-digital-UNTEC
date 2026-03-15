<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Biblioteca Digital UNTEC</title>

    <style>
        body{
            font-family: Arial;
            background-color:#f4f4f4;
            text-align:center;
            margin-top:100px;
        }

        .container{
            background:white;
            width:400px;
            margin:auto;
            padding:30px;
            border-radius:10px;
            box-shadow:0px 0px 10px rgba(0,0,0,0.1);
        }

        input{
            width:90%;
            padding:10px;
            margin:10px;
        }

        button{
            padding:10px 20px;
            background:#007bff;
            border:none;
            color:white;
            cursor:pointer;
        }
    </style>

</head>

<body>

<div class="container">

    <h2>Biblioteca Digital</h2>
    <h3>Login</h3>

    <form action="login" method="post">

        <input type="text" name="usuario" placeholder="Usuario" required/>

        <input type="password" name="password" placeholder="Contraseña" required/>

        <br>

        <button type="submit">Ingresar</button>

    </form>

</div>

</body>
</html>