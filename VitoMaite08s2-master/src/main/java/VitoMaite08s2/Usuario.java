/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VitoMaite08s2;

import java.sql.Blob;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Base64;

/**
 *
 * @author jonzu
 */
public class Usuario {

    private String email;
    private String contraseña;
    private String nombre;
    private String ciudad;
    private int edad;
    private String genero;
    private float lat;
    private float lon;
    private Blob foto;
    private int altura;
    private String colorPelo;


    public void setAltura(int altura) {
        this.altura = altura;
    }

    public void setColorPelo(String colorPelo) {
        this.colorPelo = colorPelo;
    }

    public String getContraseña() {
        return contraseña;
    }

    public int getAltura() {
        return altura;
    }

    public String getColorPelo() {
        return colorPelo;
    }

    public Usuario(String email) {
        this.email = email;
    }

    public Usuario(String nombre, int edad, String ciudad) {
        this.nombre = nombre;
        this.edad = edad;
        this.ciudad = ciudad;
    }

    public Usuario(String nombre, int edad, String ciudad, Blob foto) {
        this.nombre = nombre;
        this.edad = edad;
        this.ciudad = ciudad;
        this.foto = foto;
    }

    public Usuario(String email, String contraseña, String nombre, String ciudad, int edad, String genero, float lat, float lon, Blob foto) {
        this.email = email;
        this.contraseña = contraseña;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.edad = edad;
        this.genero = genero;
        this.lat = lat;
        this.lon = lon;
        this.foto = foto;
    }

    Usuario(String nombre, int edad, String ciudad, Blob foto, String email) {
        this.nombre = nombre;
        this.edad = edad;
        this.ciudad = ciudad;
        this.foto = foto;
        this.email = email;
    }

    Usuario(String nombre, int edad, String ciudad, Blob foto, String email, int altura, String colorPelo) {
        this.nombre = nombre;
        this.edad = edad;
        this.ciudad = ciudad;
        this.foto = foto;
        this.email = email;
        this.altura = altura;
        this.colorPelo = colorPelo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public float getLat() {
        return lat;
    }

    public void setLat(float lat) {
        this.lat = lat;
    }

    public float getLon() {
        return lon;
    }

    public void setLon(float lon) {
        this.lon = lon;
    }

    public Blob getFoto() {
        return foto;
    }

    public void setFoto(Blob foto) {
        this.foto = foto;
    }

    public String getFotoBase64() {
        if (foto != null) {
            try {
                byte[] imagenBytes = foto.getBytes(1, (int) foto.length());
                return Base64.getEncoder().encodeToString(imagenBytes);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return null; // Si no hay foto, devuelve null
    }

    @Override
    public String toString() {
        return "Usuario{"
                + "email='" + email + '\''
                + ", contraseña='" + contraseña + '\''
                + ", nombre='" + nombre + '\''
                + ", ciudad='" + ciudad + '\''
                + ", edad=" + edad
                + ", genero='" + genero + '\''
                + ", lat=" + lat
                + ", lon=" + lon
                + '}';
    }

}
