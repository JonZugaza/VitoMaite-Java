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
import java.util.Enumeration;
import java.util.List;

/**
 *
 * @author jonzu
 */
public class VerDetalles extends HttpServlet {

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
        String email = request.getParameter("email");
        Usuario usuario;
        List<String> aficiones = new ArrayList<>();

        String sql = "SELECT * FROM usuario WHERE email = ?";
        String sqlAficiones = "SELECT a.nombre FROM aficionusuario as au inner join aficion as a on au.aficion=a.id WHERE email = ?";

        try {
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            rs = stmt.executeQuery();

            if (rs.next()) {
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");
                String ciudad = rs.getString("ciudad");
                Blob foto = rs.getBlob("foto");
                int altura = rs.getInt("altura");
                String colorPelo = rs.getString("colorPelo");

                usuario = new Usuario(nombre, edad, ciudad, foto, email, altura, colorPelo);
                request.setAttribute("usuario", usuario);

                PreparedStatement stmtAficiones = conn.prepareStatement(sqlAficiones);
                stmtAficiones.setString(1, email);
                ResultSet rsAficiones = stmtAficiones.executeQuery();

                while (rsAficiones.next()) {
                    String aficionesU = rsAficiones.getString("nombre");
                    aficiones.add(aficionesU);
                }

                request.setAttribute("usuario", usuario);
                request.setAttribute("aficiones", aficiones);

            }
            HttpSession session = request.getSession();
            session.setAttribute("emailU", email);

            Enumeration<String> attributeNames = session.getAttributeNames();

            while (attributeNames.hasMoreElements()) {
                String attributeName = attributeNames.nextElement();
                Object attributeValue = session.getAttribute(attributeName);

                System.out.println("Atributo de sesión: " + attributeName + " = " + attributeValue);
            }
            request.getRequestDispatcher("verDetalles.jsp").forward(request, response);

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
