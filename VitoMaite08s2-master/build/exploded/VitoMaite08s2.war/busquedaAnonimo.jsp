<%-- 
    Document   : busquedaAnonimo
    Created on : 20 dic 2024, 20:14:16
    Author     : jonzu
--%>

<%@page import="VitoMaite08s2.Usuario"%>
<%@page import="VitoMaite08s2.Usuario"%>
<%@page import="VitoMaite08s2.GestorBD"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.Statement"%>
<%@page import="java.sql.Connection"%>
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
                        <a href="htmlEU/busquedaAnonimo.html">Poner en euskera</a>              
                    </li>
                    <li>
                        <a href="htmlIN/busquedaAnonimo.html">Poner en inglés</a>              
                    </li>
                    <li><a href="consejosSeguridad.jsp">Consejos de seguridad</a></li>
                </ul>
            </div>
        </nav>

        <main>         
            <h1>Buscar Candidato/as</h1>
            <form id="busqueda" method="get" action="BusquedaAnonimo">
                <label for="queBusco">¿Qué estoy buscando?</label>
                <select id="genero" name="genero">
                    <option value="M">Busco mujeres</option>
                    <option value="H">Busco hombres</option>
                    <option value="ambos">Busco ambos géneros</option>
                </select>


                <label for="rangoEdad">¿Qué edad tendrán mis pretendientes?</label>
                <input type="number" id="edadMin" name="edadMin" placeholder="Edad mínima" min="18" max="100">
                <input type="number" id="edadMax" name="edadMax" placeholder="Edad máxima" min="18" max="100">

                <label for="ciudad">¿De dónde van a ser?</label>
                <select id="ciudad" name="ciudad">
                    <option value="Vitoria">Vitoria</option>
                    <option value="Bilbao">Bilbao</option>
                    <option value="Donostia">Donostia</option>
                </select>

                <button type="submit" id="botonBuscar">Buscar</button>
            </form>
            <div id="resultado">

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
                                <% for (Usuario usuario : usuarios) { %>
                                <tr>
                                    <td><%= usuario.getNombre() %></td>
                                    <td><%= usuario.getEdad() %> años</td>
                                    <td><%= usuario.getCiudad() %></td>
                                    <td>
                                        <img src="img/anonimo.jpg" alt="img/anonimo.jpg"/> 
                                    </td>
                                    <td>
                                        <a href="login.jsp">Ver más detalles</a>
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



