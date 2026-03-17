package com.ces.trabajo2.models;

import java.util.List;

public class Anime {

    private String nombre;
    private int episodios;
    private String estudio;
    private List<Personaje> personajes;

    public Anime(String nombre, int episodios, String estudio, List<Personaje> personajes) {
        this.nombre = nombre;
        this.episodios = episodios;
        this.estudio = estudio;
        this.personajes = personajes;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEpisodios() {
        return episodios;
    }

    public String getEstudio() {
        return estudio;
    }

    public List<Personaje> getPersonajes() {
        return personajes;
    }
}
