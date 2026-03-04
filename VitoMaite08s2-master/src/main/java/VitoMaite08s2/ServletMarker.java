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
public class ServletMarker extends HttpServlet {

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
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ServletMarker</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ServletMarker at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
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
    // Servlet
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Marker> markers = getMarkersFromDatabase(); 
        String json = convertListToJson(markers); 

        String cercaniaValue = request.getParameter("cercania"); 

        if (cercaniaValue != null) {
            double radio = Double.parseDouble(cercaniaValue);
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();

            out.print("{\"radio\": \"" + radio + "\", \"markers\": " + json + "}"); 
            out.flush();
        } else {
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.print("{\"radio\": \"0.5\", \"markers\": " + json + "}"); 
            out.flush();
        }
    }

    private String convertListToJson(List<Marker> markers) {
        StringBuilder json = new StringBuilder("[");

        for (Marker marker : markers) {
            json.append(marker.toJson()).append(",");
        }

        if (!markers.isEmpty()) {
            json.deleteCharAt(json.length() - 1); 
        }
        json.append("]");

        return json.toString();
    }

    private List<Marker> getMarkersFromDatabase() {
        List<Marker> markers = new ArrayList<>();

        try {
            String sql = "SELECT lat, lon,nombre, edad, ciudad FROM usuario";
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Usuario usuario = new Usuario(
                        rs.getString("nombre"),
                        rs.getInt("edad"),
                        rs.getString("ciudad"));
                double lat = rs.getDouble("lat");
                double lon = rs.getDouble("lon");
                Marker marker = new Marker(lat, lon, usuario);
                markers.add(marker);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {

            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return markers;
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
