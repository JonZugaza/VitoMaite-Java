<%-- 
    Document   : modificarPerfil
    Created on : 19 dic 2024, 19:41:12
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
                        <a href="htmlEU/modificarPerfil.html">Poner en euskera</a>              
                    </li>
                    <li>
                        <a href="htmlIN/modificarPerfil.html">Poner en inglés</a>              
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
            <h2>Modificar Perfil</h2>
            <form action="ModificarPerfil" method="post">
                <label for="ciudad">Selecciona tu ciudad:</label>
                <select id="ciudad" name="ciudad" required>
                    <option value="Gasteiz">Gasteiz</option>
                    <option value="Bilbao">Bilbao</option>
                    <option value="Donostia">Donostia</option>
                </select>

                <label for="foto">Selecciona tu nueva foto:</label>
                <input type="file" id="foto" accept="image/*" onchange="convertirImagenABase64()">

                <input type="hidden" id="fotoBase64" name="fotoBase64">

                <img id="preview" style="display:none; max-width: 100px; max-height: 100px; margin-top: 10px; border-radius: 10px;">

                <button type="submit">Confirmar Cambios</button>
            </form>

            <script>
                function convertirImagenABase64() {
                    const fileInput = document.getElementById('foto');
                    const preview = document.getElementById('preview');
                    const hiddenInput = document.getElementById('fotoBase64');

                    if (fileInput.files && fileInput.files[0]) {
                        const reader = new FileReader();

                        reader.onload = function (e) {

                            hiddenInput.value = e.target.result;

                            preview.src = e.target.result;
                            preview.style.display = 'block';
                        };

                        reader.readAsDataURL(fileInput.files[0]);
                    }
                }
            </script>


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
