<%@ page import="com.example.userregistration.model.User" %>
<%
    User user = (User) request.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cadastro Realizado</title>
</head>
<body>
    <h2>Usuário cadastrado com sucesso!</h2>
    <p><strong>Nome:</strong> <%= user.getName() %></p>
    <p><strong>E-mail:</strong> <%= user.getEmail() %></p>

    <a href="home.html">Voltar para Home</a>
</body>
</html>
