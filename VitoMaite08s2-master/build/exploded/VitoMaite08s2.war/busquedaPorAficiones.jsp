<%-- 
    Document   : busquedaPorAficiones
    Created on : 19 dic 2024, 19:35:23
    Author     : jonzu
--%>
<%@page import="java.util.List"%>
<%@page import="VitoMaite08s2.Usuario"%>
<%@page import="VitoMaite08s2.Usuario"%>
<%@page import="java.sql.SQLException"%>
<%@page import="VitoMaite08s2.GestorBD"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.Statement"%>
<%@page import="java.sql.Connection"%>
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
                        <a href="htmlEU/busquedaPorAficiones.html">Poner en euskera</a>              
                    </li>
                    <li>
                        <a href="htmlIN/busquedaPorAficiones.html">Poner en inglés</a>              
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
            <div id="busquedaAficiones">
                <h2>¿Qué aficiones quieres que tengan tus pretendientes?</h2>
                <form method="post" action="BuscarPorAficiones"> 

                    <%
                        Connection conn = null;
                        Statement stmt = null;
                        ResultSet rs = null;

                        try {
                            conn = GestorBD.obtGestorLD().conectarBD();
                            String sql = "SELECT * from aficion order by id asc";
                            stmt = conn.createStatement();
                            rs = stmt.executeQuery(sql);

                            while (rs.next()) {
                                String nombreAficion = rs.getString("nombre");
                                int id = rs.getInt("id");
                    %>

                    <input type="checkbox" name="aficiones" value="<%= id%>"> <%= nombreAficion%><br>

                    <%
                            }
                        } catch (SQLException ex2) {
                            System.out.println("No se pudo leer de la tabla aficion: " + ex2);
                        } finally {
                            try {
                                if (rs != null) {
                                    rs.close();
                                }
                                if (stmt != null) {
                                    stmt.close();
                                }
                            } catch (SQLException e) {
                                e.printStackTrace();
                            }

                        }
                    %>
                    <button type="submit" id="botonBuscar">Buscar usuarios</button>
                </form>
            </div> 
            <div id="resultados">
                <%
                    List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");

                    if (usuarios != null && !usuarios.isEmpty()) {
                %>
                <table class="tabla-usuarios">
                    <thead>
                        <tr>
                            <th>Nombre</th>
                            <th>Edad</th>
                            <th>Ciudad</th>
                            <th>Foto</th>
                            <th>Detalles</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (Usuario usuario : usuarios) {%>
                        <tr>
                            <td><%= usuario.getNombre()%></td>
                            <td><%= usuario.getEdad()%> años</td>
                            <td><%= usuario.getCiudad()%></td>
                            <td>
                                <img src="data:image/jpeg;base64,<%= usuario.getFotoBase64()%>" alt="Foto del usuario" style="width: 100px; height: 100px;" />
                            </td>
                            <td>
                                <form name="formularioVMS" id="formularioVMS" method="get" action="VerDetalles">
                                    <input type="hidden" name="email" value="<%= usuario.getEmail()%>">
                                    <button type="submit" id="botonVMS">Ver más detalles</button>
                                </form>  
                            </td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
                <%
                } else if (usuarios != null) {
                %>
                <p>No se encontraron usuarios.</p>
                <%
                    }
                %>
            </div>
        </form>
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
