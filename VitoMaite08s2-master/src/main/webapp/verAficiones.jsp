<%-- 
    Document   : verAficiones
    Created on : 19 dic 2024, 19:41:45
    Author     : jonzu
--%>

<%@page import="VitoMaite08s2.Aficion"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
    <head>
        <title>VitoMaite08</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" type="text/css" href="css/estilos.css">
        <link rel="icon" type="image/ico" href="img/favicon.ico">
    </head>

    <body>
        <header id="cabeceralogo">
            <div>
                <h1>VitoMaite08</h1>
            </div>
        </header>

        <nav id="menuprincipal">
            <div>
                <ul id="listamenu">
                    <li>
                        <a href="htmlEU/verAficiones.html">Poner en euskera</a>              
                    </li>
                    <li>
                        <a href="htmlIN/verAficiones.html">Poner en inglés</a>              
                    </li>
                    <li><a href="consejosSeguridad.jsp">Consejos de seguridad</a></li>
                </ul>
            </div>
        </nav>
        <main>
            <div id="cerrarSesionContainer"> 
                <form name="formularioCS" id="formularioCS" method="get" action="CerrarSesion">
                    <button type="submit" id="botonCS">Cerrar Sesión</button>
                </form>
            </div>
            <h2>Tus aficiones son:</h2>
            <div id="resultado">    
                <%
                    List<Aficion> aficiones = (List<Aficion>) request.getAttribute("aficiones");

                    if (aficiones != null && !aficiones.isEmpty()) {
                        for (Aficion aficion : aficiones) {
                %>
                <li><%= aficion.getNombre()%></li>
               <%
                    }
                } else {
                %>
                <p>No tienes ninguna afición.</p>
                <%
                    }
                %>
            </div>
        </main>
        <footer id="pielogo">
            <div>
                <section class="seccionpie">
                    <div>VitoMaite08, Hodei Garmendia eta Jon Zugaza</div>
                    <small>&copy; Derechos Reservados 2024</small>
                </section>
            </div>
        </footer>
    </body>
</html>
