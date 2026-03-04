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
public class VerAficiones extends HttpServlet {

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
        List<Aficion> aficiones = new ArrayList<>();

        String sql = "SELECT a.id, a.nombre FROM aficion as a inner JOIN aficionUsuario as au on a.id = au.aficion WHERE email = ?";

        try {

            stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);

            rs = stmt.executeQuery();
            System.out.println(stmt);

            rs = stmt.executeQuery();

            while (rs.next()) {
                                int id = rs.getInt("id");

                String nombre = rs.getString("nombre");
                aficiones.add(new Aficion (id, nombre));
            }

            System.out.println("Aficiones: " + aficiones);

            stmt.close();
            request.setAttribute("aficiones", aficiones);

            String btnVA = request.getParameter("btnVA");
            String btnEA = request.getParameter("btnEA");

            if (btnVA != null && btnVA.equals("ver aficiones")) {

                request.getRequestDispatcher("verAficiones.jsp").forward(request, response);

            } else if (btnEA != null && btnEA.equals("eliminar aficiones")) {

                request.getRequestDispatcher("eliminarAficiones.jsp").forward(request, response);
            }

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
