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
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jonzu
 */
public class AlgoritmoMatching extends HttpServlet {
    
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
        int edad = (int) session.getAttribute("edad");
        List<Usuario> usuarios = new ArrayList<>();
        String sql = 
            "SELECT distinct u.* FROM usuario u " +
            "INNER JOIN aficionusuario au ON u.email = au.email " +
            "WHERE u.edad BETWEEN ? AND ? and u.email<>? " +
            "AND au.aficion IN (SELECT id FROM aficion WHERE id IN (SELECT aficion FROM aficionusuario WHERE email = ?)) " +
            "ORDER BY u.edad ASC";

        try {

            int edadMin = edad - 5;
            int edadMax = edad + 5;

            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, edadMin);  
            stmt.setInt(2, edadMax);  
            stmt.setString(3, email);  
            stmt.setString(4, email);  

            rs = stmt.executeQuery();

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                int edadU = rs.getInt("edad");
                String ciudad = rs.getString("ciudad");
                Blob foto = rs.getBlob("foto");
                String emailU = rs.getString("email");

                usuarios.add(new Usuario(nombre, edadU, ciudad, foto, emailU));
            }

            stmt.close();
            request.setAttribute("usuariosAM", usuarios);

            request.getRequestDispatcher("busquedaNormal.jsp").forward(request, response);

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
