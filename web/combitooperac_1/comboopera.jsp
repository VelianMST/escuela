<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%@ page import="clasecombito.clasesita" %>
    <%
        if (request.getParameter("ok") != null) {
            String cadenita = "";
            int numerito = 0;
            int numerito2 = 0;

            clasesita objetito = new clasesita();

            objetito.setDato(Integer.parseInt(request.getParameter("datito")));
            objetito.setDato2(Integer.parseInt(request.getParameter("datito2")));

            cadenita = request.getParameter("combito");

            if (cadenita.equals("sumar")) {
                out.println("el resultado es " + (objetito.suma()));
            } else {
                if (cadenita.equals("restar")) {
                    out.println("el resultado es " + (objetito.resta()));
                } else {
                    if (cadenita.equals("multiplicar")) {
                        out.println("el resultado es " + (objetito.multiplica()));
                    } else {
                        if (cadenita.equals("dividir")) {
                            out.println("el resultado es " + (objetito.divide()));
                        }
                    }
                }
            }
        }
    %>
    <br><br><br>
    <a href="index.html">regresar</a>
    </body>
</html>
    
