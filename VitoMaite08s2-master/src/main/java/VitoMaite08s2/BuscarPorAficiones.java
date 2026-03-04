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
public class BuscarPorAficiones extends HttpServlet {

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

        String[] aficionesSeleccionadas = request.getParameterValues("aficiones");
        List<Usuario> usuarios = new ArrayList<>();

        if (aficionesSeleccionadas != null) {
            for (String aficion : aficionesSeleccionadas) {
                System.out.println("Afición seleccionada: " + aficion);
            }
        } else {
            System.out.println("No se seleccionaron aficiones.");
        }

        String sql = "select u.nombre, u.edad, u.ciudad, u.foto, u.email from usuario as u "
                + "inner join aficionusuario as au on u.email = au.email "
                + "where u.email <> ? and au.aficion = ?";

        try {
            if (aficionesSeleccionadas != null && aficionesSeleccionadas.length > 0) {
                for (String aficion : aficionesSeleccionadas) {
                    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                        stmt.setString(1, email);
                        stmt.setInt(2, Integer.parseInt(aficion));

                        try (ResultSet rs = stmt.executeQuery()) {
                            while (rs.next()) {
                                String nombre = rs.getString("nombre");
                                int edad = rs.getInt("edad");
                                String ciudad1 = rs.getString("ciudad");
                                Blob foto = rs.getBlob("foto");
                                String emailU = rs.getString("email");

                                usuarios.add(new Usuario(nombre, edad, ciudad1, foto, emailU));
                            }
                        }
                    }
                }
            }
            session.setAttribute("emailU", email);

            request.setAttribute("usuarios", usuarios);
            request.getRequestDispatcher("busquedaPorAficiones.jsp").forward(request, response);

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
