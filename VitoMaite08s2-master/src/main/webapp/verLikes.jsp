<%-- 
    Document   : verLikes
    Created on : 19 dic 2024, 19:42:29
    Author     : jonzu
--%>

<%@page import="VitoMaite08s2.Usuario"%>
<%@page import="VitoMaite08s2.Like"%>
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
                        <a href="htmlEU/verLikes.html">Poner en euskera</a>              
                    </li>
                    <li>
                        <a href="htmlIN/verLikes.html">Poner en inglés</a>              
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
            <h2>Estas personas te han dado like:</h2>
            <div id="resultado">
                <%
                    List<Like> likes = (List<Like>) request.getAttribute("likes");
                    List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");

                    if (likes != null && !likes.isEmpty()) {
                %>
                <table class="tabla-usuarios">
                    <thead>
                        <tr>
                            <th>Nombre</th>
                            <th>Edad</th>
                            <th>Ciudad</th>
                            <th>Fecha</th>
                            <th>Foto</th>
                            <th>Devolver Like</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (int i = 0; i < likes.size(); i++) {
                                Like like = likes.get(i);
                                Usuario usuario = usuarios.get(i);
                        %>
                        <tr>
                            <td><%= usuario.getNombre()%></td>
                            <td><%= usuario.getEdad()%> años</td>
                            <td><%= usuario.getCiudad()%></td>
                            <td><%= like.getFecha()%></td>
                            <td>
                                <img src="data:image/jpeg;base64,<%= usuario.getFotoBase64()%>" alt="Foto del usuario" style="width: 100px; height: 100px;" />
                            </td>
                            <td>
                                <form name="formularioDL" id="formularioDL" method="get" action="DevolverLike">
                                    <input type="hidden" name="email2" value="<%= usuario.getEmail() %>" />
                                    <button type="submit" id="botonDL">Devolver like</button>
                                </form>                         
                            </td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
                <%
                } else {
                %>
                <p>No tienes ningún like.</p>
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
