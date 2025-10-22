<%@ page errorPage="unexpectedError.jsp" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Resultado da Média</title>
</head>
<body>
    <h2>Resultado Final</h2>
    <p>Nota 1: ${nota1}</p>
    <p>Nota 2: ${nota2}</p>
    <p>Nota 3: ${nota3}</p>
    <hr>
    <p><strong>Média Final:</strong> ${media}</p>
    <p><strong>Status:</strong> ${status}</p>

    <br>
    <a href="form.html">Calcular novamente</a>
    <a href="home.html">Voltar para Home</a>
</body>
</html>
