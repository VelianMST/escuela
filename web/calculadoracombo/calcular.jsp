<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="calculadora.clasesita1" %>

<!DOCTYPE html>
<html>
<head>
    <title>Resultado</title>
</head>
<body>

<%
    clasesita1 figurita = new clasesita1();

    if(request.getParameter("operacion") != null){

        figurita.setValor1(Integer.parseInt(request.getParameter("valor1")));
        figurita.setValor2(Integer.parseInt(request.getParameter("valor2")));

        String op = request.getParameter("operacion");

        if(op.equals("suma")){
            out.println("El resultado es " + figurita.sumaa());
        } else if(op.equals("resta")){
            out.println("El resultado es " + figurita.restaa());
        } else if(op.equals("multiplica")){
            out.println("El resultado es " + figurita.multiplicaa());
        } else if(op.equals("divide")){
            out.println("El resultado es " + figurita.dividee());
        }
    }
%>

<br><br>
<a href="../index.html">
    <h3>Regresar</h3>
</a>

</body>
</html>
