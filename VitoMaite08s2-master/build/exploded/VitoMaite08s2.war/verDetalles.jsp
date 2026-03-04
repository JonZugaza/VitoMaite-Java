<%-- 
    Document   : verDetalles
    Created on : 4 ene 2025, 13:49:08
    Author     : jonzu
--%>

<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@page import="VitoMaite08s2.Usuario"%>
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
            <h1>Detalles del Usuario</h1>
            <%
                Usuario usuario = (Usuario) request.getAttribute("usuario");
                List<String> aficiones = (List<String>) request.getAttribute("aficiones");

                if (usuario != null) {
            %>
            <div class="usuario-detalles">
                <h2><%= usuario.getNombre()%></h2>
                <p><strong>Edad:</strong> <%= usuario.getEdad()%> años</p>
                <p><strong>Ciudad:</strong> <%= usuario.getCiudad()%></p>
                <img src="data:image/jpeg;base64,<%= usuario.getFotoBase64()%>" alt="Foto del usuario" style="width: 200px; height: 200px;" />
                <p><strong>Altura:</strong> <%= usuario.getAltura()%> cm</p>
                <p><strong>Color de pelo:</strong> <%= usuario.getColorPelo()%></p>
                <h3>Aficiones:</h3>
                <ul>
                    <% if (aficiones != null && !aficiones.isEmpty()) { %>
                    <% for (String aficion : aficiones) {%>
                    <li><%= aficion%></li>
                        <% } %>
                        <% } else { %>
                    <li>No tiene aficiones registradas.</li>
                        <% } %>
                </ul>
                <h3>Ubicación:</h3>
                <div id="map" style="height: 200px; width: 25%;"></div>

                <script src="https://maps.googleapis.com/maps/api/js?key=AIzaSyCTIe5r4grFo-N6i3Zlf0rIgmworbCoayk&callback=initMap" async defer></script>

                <script>
                    var latitud, longitud;

                    function initMap() {
                        navigator.geolocation.getCurrentPosition(function (position) {
                            latitud = position.coords.latitude;
                            longitud = position.coords.longitude;

                            var myLatLng = {lat: latitud, lng: longitud};

                            var map = new google.maps.Map(document.getElementById('map'), {
                                center: myLatLng,
                                zoom: 12
                            });

                            +new google.maps.Marker({
                                position: myLatLng,
                                map: map,
                                title: "Ubicación actual",
                                icon: 'https://maps.google.com/mapfiles/ms/icons/blue-dot.png'
                            });

                            fetch('ServletMarkerUnico')
                                    .then(response => response.json())
                                    .then(markers => {

                                        markers.forEach(marker => {

                                            const mapMarker = new google.maps.Marker({
                                                position: {lat: marker.lat, lng: marker.lon},
                                                map: map,
                                            });
      
                                        });
                                    })
                                    .catch(err => console.error('Error al obtener los marcadores:', err));
                        });
                    }
                </script>
            </div>
            <%
            } else {
            %>
            <p>Usuario no encontrado.</p>
            <%
                }
            %>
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

