<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%@page import="calculadora.clasesita1" %>
        <%
            clasesita1 figurita = new clasesita1();
            if(request.getParameter("ok") !=null || request.getParameter("ok1") !=null || request.getParameter("ok2") !=null || request.getParameter("ok3") !=null){
               figurita.setValor1(Integer.parseInt(request.getParameter("valor1")));
               figurita.setValor2(Integer.parseInt(request.getParameter("valor2")));
            if ( request.getParameter("ok") !=null){
                    out.println("el resultado es "+(figurita.sumaa()));
            }else 
              if ( request.getParameter("ok1") !=null){
                        out.println("el resultado es "+(figurita.restaa()));
            }else 
                if ( request.getParameter("ok2") !=null){
                                out.println("el resultado es "+(figurita.multiplicaa()));
            }else
                  if ( request.getParameter("ok3") !=null){
                                out.println("el resultado es "+(figurita.dividee()));
            }
            }
        %>
        <a href="../index.html">
            <h3>regresar</h3>
        </a>
    </body>
</html>
