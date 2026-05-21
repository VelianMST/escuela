
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
    <%@ page import="tablita.clasesita" %>
    <%
        clasesita objetito = new clasesita();
        int valor = Integer.parseInt(request.getParameter("dato"));
        objetito.setDatito(valor);
        String temp1 = request.getParameter("calcular");

        if (temp1 != null) {
            out.println("<html><table style='border: 2px solid black;'>");
            for (int i = 1; i <= 10; ++i) {

                if ((i % 2) == 0)
                    out.println("<tr bgcolor=yellow>");
                else
                    out.println("<tr>");

                out.println("<td>" + valor + "</td>");
                out.println("<td>" + "x" + "</td>");
                out.println("<td>" + i + "</td>");
                out.println("<td>" + objetito.regreso(i) + "</td>");
                out.println("</tr>");
            }
            out.println("</table></html>");
            out.println("<img height=52 width=60 src=doors.jpeg>");
        }
        %>
    </body>
</html>
