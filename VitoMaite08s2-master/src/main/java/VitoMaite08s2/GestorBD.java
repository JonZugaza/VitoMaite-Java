/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VitoMaite08s2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author jonzu
 */
public class GestorBD {
        private static GestorBD miGestorLD;

    private GestorBD() {

    }

    public static GestorBD obtGestorLD() {
        if (miGestorLD == null) {
            miGestorLD = new GestorBD();
        }

        return miGestorLD;
    }

        private Connection conn;

    public Connection conectarBD() {
        if (conn == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                //String strConn = "jdbc:mysql://localhost:3306/VitoMaiteBD?ServerTimezone=UTC";
                String strConn = "jdbc:mysql://localhost:3306/VitoMaite08";
                
                conn = DriverManager.getConnection(strConn , "root", "root");

                System.out.println("Se ha conectado.");

            } catch (ClassNotFoundException ex1) {
                System.out.println("No se ha conectado: " + ex1);
                ex1.printStackTrace();
            } catch (SQLException ex2) {
                System.out.println("No se ha conectado:" + ex2);
                ex2.printStackTrace();
            }
        }
        return conn;
    }

    public void desconectarBD() {
        System.out.println("se cierra la conexion");
        try {
            conn.close();
        } catch (SQLException ex) {
            System.out.println("No se pudo cerrar la conexion");
            System.out.println(ex.getMessage());
        }
    }
}
