<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%@page import="botonesareass.clasesita" %>
        <%
            clasesita figurita = new clasesita();
            if ( request.getParameter("ok") !=null){
            figurita.setBase(Integer.parseInt(request.getParameter("base")));
            figurita.setAltura(Integer.parseInt(request.getParameter("altura")));
            
            out.println("el area del triangulo es "+(figurita.areaa()));
            }
        %>
        <a href="../index.html">
            <h3>regresar</h3>
        </a>
    </body>
</html>
