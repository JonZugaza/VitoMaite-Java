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
import java.util.Base64;

/**
 *
 * @author jonzu
 */
public class IniciarSesion extends HttpServlet {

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
        String contraseña = request.getParameter("contraseña");

        if (comprobarCredenciales(email, contraseña)) {

            HttpSession session = request.getSession();

            session.setAttribute("email", email);

            Usuario u = recuperarUsuario(email);

            session.setAttribute("nombre", u.getNombre());
            
            session.setAttribute("genero", u.getGenero());

            session.setAttribute("edad", u.getEdad());
                        session.setAttribute("ciudad", u.getCiudad());

            Blob blob = u.getFoto();
            if (blob != null) {
                try {

                    byte[] imagenBytes = blob.getBytes(1, (int) blob.length());

                    String imagenBase64 = Base64.getEncoder().encodeToString(imagenBytes);
                    session.setAttribute("imagenBase64", imagenBase64); 

                } catch (SQLException e) {
                    e.printStackTrace();
                }
            } else {
                session.setAttribute("imagenBase64", null);
            }

            response.sendRedirect("menu.jsp");
        } else {
            request.setAttribute("mensajeError", "Correo o contraseña incorrectos.");

            request.getRequestDispatcher("index.jsp").forward(request, response);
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

    private boolean comprobarCredenciales(String email, String contraseña) {

        try {

            String sql = "select * from usuario where email = ? and contraseña = ?";

            stmt = conn.prepareStatement(sql);

            stmt.setString(1, email);
            stmt.setString(2, contraseña);

            rs = stmt.executeQuery();

            return rs.next();

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    private Usuario recuperarUsuario(String pEmail) {

        try {

            String sql = "select * from usuario where email = ?;";

            stmt = conn.prepareStatement(sql);

            stmt.setString(1, pEmail);

            System.out.println(stmt);

            rs = stmt.executeQuery();

            Usuario u = null;

            if (rs.next()) {
                String email = rs.getString("email");
                String contraseña = rs.getString("contraseña");
                String nombre = rs.getString("nombre");
                String ciudad = rs.getString("ciudad");
                int edad = rs.getInt("edad");
                String genero = rs.getString("genero");
                float lat = rs.getFloat("lat");
                float lon = rs.getFloat("lon");
                Blob foto = rs.getBlob("foto"); 

                u = new Usuario(email, contraseña, nombre, ciudad, edad, genero, lat, lon, foto);
            }

            return u;

        } catch (SQLException e) {

            e.printStackTrace();
            return null;

        }

    }
}
