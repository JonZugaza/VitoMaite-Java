<%-- 
    Document   : busquedaPorGeolocalizacion
    Created on : 19 dic 2024, 19:36:29
    Author     : jonzu
--%>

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
                        <a href="htmlEU/busquedaPorGeolocalizacion.html">Poner en euskera</a>              
                    </li>
                    <li>
                        <a href="htmlIN/busquedaPorGeolocalizacion.html">Poner en inglés</a>              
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
            <h2>Búsqueda por geolocalización, escoge el rango de cercanía:</h2>
            <select id="cercania" name="cercania">
                <option value="0.5">0,5 kms</option>
                <option value="1">1 km</option>
                <option value="1.5">1,5 kms</option>
                <option value="2">2 kms</option>
                <option value="5">5 kms</option>
                <option value="10">10 kms</option>
                <option value="50">50 kms</option>
            </select>
            <button type="button" id="botonBuscar">Buscar</button>
            <div id="map" style="height: 400px; width: 100%;"></div>

            <script src="https://maps.googleapis.com/maps/api/js?key=AIzaSyCTIe5r4grFo-N6i3Zlf0rIgmworbCoayk&callback=initMap&libraries=geometry" async defer></script>

            <script>
                var map;
                var circle = null;

                function initMap() {
                    navigator.geolocation.getCurrentPosition(function (position) {
                        var latitud = position.coords.latitude;
                        var longitud = position.coords.longitude;

                        var myLatLng = {lat: latitud, lng: longitud};

                        map = new google.maps.Map(document.getElementById('map'), {
                            center: myLatLng,
                            zoom: 12
                        });

                        new google.maps.Marker({
                            position: myLatLng,
                            map: map,
                            title: "Ubicación actual",
                            icon: 'https://maps.google.com/mapfiles/ms/icons/blue-dot.png'
                        });
                    });
                }

                function enviarCercania() {
                    var cercaniaValue = document.getElementById('cercania').value;

                    fetch('ServletMarker?cercania=' + cercaniaValue)
                            .then(response => response.json())
                            .then(data => {

                                var radio = parseFloat(data.radio) * 1000;
                                var markersData = data.markers;

                                if (circle) {
                                    circle.setMap(null);
                                }

                                navigator.geolocation.getCurrentPosition(function (position) {
                                    var latitud = position.coords.latitude;
                                    var longitud = position.coords.longitude;

                                    var myLatLng = {lat: latitud, lng: longitud};

                                    circle = new google.maps.Circle({
                                        map: map,
                                        center: myLatLng,
                                        radius: radio,
                                        strokeColor: '#FF0000',
                                        strokeOpacity: 0.8,
                                        strokeWeight: 2,
                                        fillColor: '#FF0000',
                                        fillOpacity: 0.35
                                    });

                                    markersData.forEach(function (markerData) {
                                        var markerPosition = new google.maps.LatLng(markerData.lat, markerData.lon);
                                        var distance = google.maps.geometry.spherical.computeDistanceBetween(markerPosition, circle.getCenter());

                                        if (distance <= circle.getRadius()) {
                                            var marker = new google.maps.Marker({
                                                position: markerPosition,
                                                map: map,
                                                title: markerData.nombre + " - " + markerData.edad + " años"
                                            });

                                            var infowindow = new google.maps.InfoWindow({
                                                content: "<strong>" + markerData.nombre + "</strong><br>Edad: " + markerData.edad + " años"
                                            });

                                            marker.addListener('click', function () {
                                                infowindow.open(map, marker);
                                            });
                                        }
                                    });
                                });
                            })
                            .catch(err => console.log('Error al enviar la cercanía al servlet:', err));
                }

                document.getElementById('botonBuscar').addEventListener('click', function (event) {
                    event.preventDefault();
                    enviarCercania();
                });
            </script>

        </main>
    </body>
</html>


