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
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jonzu
 */
public class VerMatches extends HttpServlet {
    
    private Connection conn;
    private PreparedStatement stmt;
    private ResultSet rs;

    @Override
    public void init(ServletConfig config) throws ServletException {

        super.init(config);
        conn = GestorBD.obtGestorLD().conectarBD();
    }

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session = request.getSession();
    String email = (String) session.getAttribute("email");

    List<Like> matches = new ArrayList<>();
    List<Usuario> usuarios = new ArrayList<>();

    String sqlLikes = "SELECT id, usuario1, usuario2, fecha FROM likes WHERE usuario1 = ?";

    String sqlUsuarios = "SELECT nombre, edad, ciudad, foto, email FROM usuario WHERE email = ?";

    try {
        stmt = conn.prepareStatement(sqlLikes);
        stmt.setString(1, email);
        rs = stmt.executeQuery();

        while (rs.next()) {
            int id = rs.getInt("id");
            String usuario1 = rs.getString("usuario1");
            String usuario2 = rs.getString("usuario2");
            LocalDateTime fecha = rs.getTimestamp("fecha").toLocalDateTime();

            String sqlCheckMatch = "SELECT id FROM likes WHERE usuario1 = ? AND usuario2 = ?";
            PreparedStatement stmtCheckMatch = conn.prepareStatement(sqlCheckMatch);
            stmtCheckMatch.setString(1, usuario2); 
            stmtCheckMatch.setString(2, usuario1); 
            ResultSet rsMatch = stmtCheckMatch.executeQuery();

            if (rsMatch.next()) {

                matches.add(new Like(id, usuario1, usuario2, fecha));

                PreparedStatement stmtUsuario = conn.prepareStatement(sqlUsuarios);
                stmtUsuario.setString(1, usuario2);
                ResultSet rsUsuario = stmtUsuario.executeQuery();

                if (rsUsuario.next()) {
                    String nombre = rsUsuario.getString("nombre");
                    int edad = rsUsuario.getInt("edad");
                    String ciudad = rsUsuario.getString("ciudad");
                    Blob foto = rsUsuario.getBlob("foto");
                    String emailU = rsUsuario.getString("email");


                    usuarios.add(new Usuario(nombre, edad, ciudad, foto, emailU));
                }
                stmtUsuario.close();
            }
            stmtCheckMatch.close();
        }

        request.setAttribute("matches", matches);
        request.setAttribute("usuarios", usuarios);

        request.getRequestDispatcher("verMatches.jsp").forward(request, response);

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
