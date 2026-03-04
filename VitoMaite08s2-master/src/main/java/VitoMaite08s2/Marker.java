/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VitoMaite08s2;

/**
 *
 * @author jonzu
 */
public class Marker {
    private double lat;
    private double lon;
    private Usuario usuario;

    public Marker(double lat, double lon, Usuario usuario) {
        this.lat = lat;
        this.lon = lon;
        this.usuario = usuario;
    }

    // Getters y Setters
    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public double getLon() {
        return lon;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String toJson() {
        return "{\"lat\":" + lat + ",\"lon\":" + lon + ",\"nombre\":\"" + usuario.getNombre() + "\",\"edad\":" + usuario.getEdad() + "}";
    }
}
