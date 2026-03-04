/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VitoMaite08s2;

import java.time.LocalDateTime;

/**
 *
 * @author jonzu
 */
public class Like {

    private int id;
    private String usuario1;
    private String usuario2;
    private LocalDateTime fecha;

    public void setId(int id) {
        this.id = id;
    }

    public void setUsuario1(String usuario1) {
        this.usuario1 = usuario1;
    }

    public void setUsuario2(String usuario2) {
        this.usuario2 = usuario2;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public String getUsuario1() {
        return usuario1;
    }

    public String getUsuario2() {
        return usuario2;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public Like(int id, String usuario1, String usuario2, LocalDateTime fecha) {
        this.id = id;
        this.usuario1 = usuario1;
        this.usuario2 = usuario2;
        this.fecha = fecha;
    }

}
