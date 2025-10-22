<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Resultado do Cálculo</title>
</head>
<body>
<h2>Resultado do Cálculo</h2>

<p><strong>Salário Bruto:</strong> R$ ${String.format("%.2f", salarioBruto)}</p>
<p><strong>Desconto INSS:</strong> R$ ${String.format("%.2f", desconto)}</p>
<p><strong>Salário Líquido:</strong> R$ ${String.format("%.2f", salarioLiquido)}</p>

<br>
<a href="salario.html">Calcular novamente</a>
<a href="home.html">Voltar para Home</a>
</body>
</html>
