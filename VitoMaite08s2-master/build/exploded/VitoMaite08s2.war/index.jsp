<%-- 
    Document   : index
    Created on : 5 dic 2024, 18:48:10
    Author     : jonzu
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>VitoMaite08</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" type="text/css" href="css/estilos.css">
        <link rel="icon" type="image/x-icon" href="<%= request.getContextPath()%>/img/favicon.ico">
    </head>

    <body>
       <!-- klk -->
        <header id="cabeceralogo">
            <div>
                <h1>VitoMaite08</h1>
            </div>
        </header>

        <nav id="menuprincipal">
            <div>
                <ul id="listamenu">
                    <li>
                        <a href="htmlEU/index.html">Poner en euskera</a>              
                    </li>
                    <li>
                        <a href="htmlIN/index.html">Poner en inglés</a>              
                    </li>
                    <li><a href="consejosSeguridad.jsp">Consejos de seguridad</a></li>
                </ul>
            </div>
        </nav>
        <main>
            <section>
                <form name="formularioIS" id="formularioIS" method="get" action="IniciarSesion">
                    <p><label>Escribe tu correo: <input type="email" id="email" name="email" required></label></p>
                    <p><label>Escribe tu contraseña: <input type="password" id="contraseña" name="contraseña" autofocus></label></p>
                    <button type="submit" id="botonIS">Iniciar Sesión</button>
                    <a href="busquedaAnonimo.jsp">Buscar usuarios</a>
                </form>
                <div id="mensaje">
                    <%
                        if (request.getAttribute("mensajeError") != null) {
                    %>
                    <p style="color:red;"><%= request.getAttribute("mensajeError")%></p>
                    <%
                        }
                    %>
                </div>
            </section>
        </main>
        <footer id="pielogo">
            <div>
                <section class="seccionpie">
                    <div>VitoMaite08, Hodei Garmendia eta Jon Zugaza</div>
                    <small>&copy; Derechos Reservados 2024</small>
                </section>
            </div>
        </footer>
        <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    </body>
</html>
