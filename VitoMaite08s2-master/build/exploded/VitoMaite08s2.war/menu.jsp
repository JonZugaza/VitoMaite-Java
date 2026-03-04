<%-- 
    Document   : menu
    Created on : 19 dic 2024, 19:40:22
    Author     : jonzu
--%>

<%@page import="VitoMaite08s2.GestorBD"%>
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
                        <a href="htmlEU/menuLogueado.html">Poner en euskera</a>              
                    </li>
                    <li>
                        <a href="htmlIN/menuLogueado.html">Poner en inglés</a>              
                    </li>
                    <li><a href="consejosSeguridad.jsp">Consejos de seguridad</a></li>
                </ul>
            </div>
        </nav>
        <main>
            <div id="cerrarSesionContainer"> 
                <form name="formularioCS" id="formularioCS" method="get" action="CerrarSesion">
                    <button type="submit" id="botonCS">Cerrar Sesión</button>
                    <%
                        GestorBD gbd = GestorBD.obtGestorLD();

                        String nombreUsuario = (String) session.getAttribute("nombre");
                        String imagenBase64 = (String) session.getAttribute("imagenBase64");
                        String genero = (String) session.getAttribute("genero");

                        String fotoSrc;
                        if (imagenBase64 != null && !imagenBase64.isEmpty()) {
                            fotoSrc = "data:image/jpeg;base64," + imagenBase64;
                        } else {
                            fotoSrc = request.getContextPath() + "/img/anon.png";
                        }
                        String mensajeBienvenida;
                        if (nombreUsuario != null) {
                            if ("H".equalsIgnoreCase(genero)) {
                                mensajeBienvenida = "¡Bienvenido, " + nombreUsuario + "!";
                            } else if ("M".equalsIgnoreCase(genero)) {
                                mensajeBienvenida = "¡Bienvenida, " + nombreUsuario + "!";
                            } else {
                                mensajeBienvenida = "¡Bienvenide, " + nombreUsuario + "!"; // Neutral por defecto
                            }
                        } else {
                            mensajeBienvenida = "¡Bienvenido, anónimo!";
                        }%>
                    </a>
                    <a id="mensajeBienvenida"><%= mensajeBienvenida%></a>
                    <img id="fotoUsuario" alt="Foto del usuario" src="<%= fotoSrc%>" />
                </form>
            </div>
        </div>
        <section>
            <nav id="gestionarModificaciones">
                <div>
                    <ul id="gestionarmodificaciones">
                        <li>
                            <ul>
                                <li>
                                    <form action="modificarPerfil.jsp">
                                        <button type="submit" id="botonMP">Modificar perfil</button>
                                    </form>
                                </li>
                            </ul>
                        </li>
                    </ul>
                </div>
            </nav>
        </section>
        <section>
            <nav id="gestionarAficiones">
                <div>
                    <ul id="gestionaraficiones">
                        <li>
                            <ul>
                                <li>
                                    <form name="formularioVA" id="formularioVA" method="get" action="VerAficiones">
                                        <button type="submit" id="botonVA" name="btnVA" value="ver aficiones">Ver aficiones</button>
                                    </form>
                                </li>
                                <li>
                                    <form name="formularioAA" id="formularioAA" method="get" action="AficionesAAñadir">
                                        <button type="submit" id="botonAA">Añadir aficiones</button>
                                    </form>
                                </li>
                                <li>
                                    <form name="formularioEA" id="formularioEA" method="get" action="VerAficiones">
                                        <button type="submit" id="botonEA" name="btnEA" value="eliminar aficiones">Eliminar aficiones</button>
                                    </form>
                                </li>
                            </ul>
                        </li>
                    </ul>
                </div>
            </nav>
        </section>
        <section>
            <nav id="gestionarBusquedas">
                <div>
                    <ul id="gestionarbusquedas">
                        <li>
                            <ul>
                                <li>
                                    <form name="formularioBN" id="formularioBN" method="get" action="AlgoritmoMatching">
                                        <button type="submit" id="botonBN">Búsqueda normal</button>
                                    </form>
                                </li>
                                <li>
                                    <form action="busquedaPorAficiones.jsp">
                                        <button type="submit" id="botonBuscarAficiones">Búsqueda por aficiones</button>
                                    </form>
                                </li>
                                <li>
                                    <form action="busquedaPorGeolocalizacion.jsp">
                                        <button type="submit" id="botonBG">Búsqueda por geolocalización</button>
                                    </form>

                                </li>
                            </ul>
                        </li>
                    </ul>
                </div>
            </nav>
        </section>
        <section>
            <nav id="gestionarLikes">
                <div>
                    <ul id="gestionarlikes">
                        <li>
                            <ul>
                                <li>
                                    <form name="formularioLI" id="formularioLI" method="get" action="VerLikes">
                                        <button type="submit" id="botonLikes">Ver mis likes</button>
                                    </form>
                                </li>
                                <li>

                                    <form name="formularioVM" id="formularioVM method="get" action="VerMatches">
                                        <button type="submit" id="botonMatches">¿Con quién he hecho match?</button>
                                    </form>
                                </li>

                            </ul>

                        </li>
                    </ul>
                </div>
            </nav>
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
</body>
</html>

