package com.ces.trabajo2.models;

public class Personaje {

    private String nombre;
    private String habilidad;
    private int nivelPoder;

    public Personaje(String nombre, String habilidad, int nivelPoder) {
        this.nombre = nombre;
        this.habilidad = habilidad;
        this.nivelPoder = nivelPoder;
    }

    public String getNombre() {
        return nombre;
    }

    public String getHabilidad() {
        return habilidad;
    }

    public int getNivelPoder() {
        return nivelPoder;
    }
}