<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Resultado do Cálculo</title>
</head>
<body>
    <h2>Resumo do Projeto</h2>

    <p><strong>Linguagem:</strong> ${linguagem}</p>
    <p><strong>Valor base:</strong> R$ ${valorBase}</p>

    <hr>
    <p><strong>Custos adicionais:</strong></p>
    <ul>
        <li>Energia elétrica (2%): R$ ${custoEnergia}</li>
        <li>Aluguel (10%): R$ ${custoAluguel}</li>
        <li>INSS (8%): R$ ${custoInss}</li>
    </ul>

    <hr>
    <p><strong>Valor total a cobrar:</strong> R$ ${valorTotal}</p>

    <br>
    <a href="projectForm.html">Calcular outro projeto</a>
    <a href="home.html">Voltar para Home</a>
</body>
</html>
