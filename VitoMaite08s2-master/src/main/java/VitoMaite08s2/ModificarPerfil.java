/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package VitoMaite08s2;

import jakarta.servlet.ServletConfig;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author jonzu
 */
public class ModificarPerfil extends HttpServlet {

    private Connection conn;
    private PreparedStatement stmt;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        conn = GestorBD.obtGestorLD().conectarBD();
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ciudad = request.getParameter("ciudad");
        String fotoBase64 = request.getParameter("fotoBase64");

        if (ciudad == null || ciudad.isEmpty()) {
            request.setAttribute("mensaje", "Debe seleccionar una ciudad válida.");
            request.getRequestDispatcher("modificarPerfil.jsp").forward(request, response);
            return;
        }

        double[] coordenadas = obtenerCoordenadas(ciudad);
        double latitud = coordenadas[0];
        double longitud = coordenadas[1];

        String emailUsuario = (String) request.getSession().getAttribute("email");

        InputStream fotoStream = null;

        if (fotoBase64 != null && !fotoBase64.isEmpty()) {

            fotoBase64 = fotoBase64.split(",")[1];

            byte[] decodedBytes = java.util.Base64.getDecoder().decode(fotoBase64);
            fotoStream = new ByteArrayInputStream(decodedBytes);
        }

        try {

            String sql = "UPDATE usuario SET ciudad = ?, lat = ?, lon = ?, foto = ? WHERE email = ?";
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, ciudad);
            stmt.setDouble(2, latitud);
            stmt.setDouble(3, longitud);

            if (fotoStream != null) {
                stmt.setBlob(4, fotoStream);
            } else {
                stmt.setNull(4, java.sql.Types.BLOB);
            }

            stmt.setString(5, emailUsuario);
            stmt.executeUpdate();

            request.setAttribute("mensaje", "Perfil actualizado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("mensaje", "Ocurrió un error al actualizar el perfil.");
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    // conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        HttpSession session = request.getSession();
        if (fotoStream != null) {
            byte[] fotoBytes = fotoStream.readAllBytes();
            String foto = java.util.Base64.getEncoder().encodeToString(fotoBytes);
            session.setAttribute("imagenBase64", foto);
        }
        request.getRequestDispatcher("menu.jsp").forward(request, response);
    }

    private double[] obtenerCoordenadas(String ciudad) {
        if (ciudad == null) {
            return new double[]{0.0, 0.0}; // Coordenadas por defecto para casos no válidos
        }

        return switch (ciudad) {
            case "Gasteiz" ->
                new double[]{42.846718, -2.671978};
            case "Bilbao" ->
                new double[]{43.263012, -2.934985};
            case "Donostia" ->
                new double[]{43.321346, -1.985828};
            default ->
                new double[]{0.0, 0.0};
        };
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
