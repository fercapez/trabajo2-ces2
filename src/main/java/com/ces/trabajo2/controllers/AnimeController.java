package com.ces.trabajo2.controllers;

import com.ces.trabajo2.models.Anime;
import com.ces.trabajo2.models.Personaje;
import com.ces.trabajo2.repositories.AnimeRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class AnimeController {

    @GetMapping("peticion1")
    public String peticion1(Model model) {

        List<Anime> animes = AnimeRepository.obtenerAnimes();

        List<String> nombres = animes.stream()
                .map(Anime::getNombre)
                .toList();

        model.addAttribute("nombres", nombres);

        return "vista1";
    }

    @GetMapping("peticion2")
    public String peticion2(Model model){

        List<Anime> animes = AnimeRepository.obtenerAnimes();

        var estadisticas = animes.stream()
                .flatMap(anime -> anime.getPersonajes().stream())
                .mapToInt(personaje -> personaje.getNivelPoder())
                .summaryStatistics();

        String salida = String.format(
                "Conteo: %d | Suma: %d | Promedio: %.2f | Min: %d | Max: %d",
                estadisticas.getCount(),
                estadisticas.getSum(),
                estadisticas.getAverage(),
                estadisticas.getMin(),
                estadisticas.getMax()
        );

        model.addAttribute("salida", salida);

        return "vista2";
    }

    @GetMapping("peticion3")
    public String peticion3(Model model){

        List<Anime> animes = AnimeRepository.obtenerAnimes();

        List<Personaje> personajes = animes.stream()
                .flatMap(anime -> anime.getPersonajes().stream())
                .toList();

        List<String> nombres = personajes.stream()
                .map(Personaje::getNombre)
                .toList();

        model.addAttribute("personajes", nombres);

        return "vista3";
    }
    @GetMapping("peticion4")
    public String peticion4(Model model){

        List<Anime> animes = AnimeRepository.obtenerAnimes();

        Boolean sinPersonajes = animes.stream()
                .anyMatch(anime -> anime.getPersonajes().isEmpty());

        Boolean masDeUno = animes.stream()
                .anyMatch(anime -> anime.getPersonajes().size() > 1);

        Boolean masDeTres = animes.stream()
                .noneMatch(anime -> anime.getPersonajes().size() > 3);

        model.addAttribute("sinPersonajes", sinPersonajes);
        model.addAttribute("masDeUno", masDeUno);
        model.addAttribute("masDeTres", masDeTres);

        return "vista4";
    }
    @GetMapping("peticion5")
    public String peticion5(Model model){

        List<Anime> animes = AnimeRepository.obtenerAnimes();

        Optional<Personaje> personajeMasFuerte = animes.stream()
                .flatMap(anime -> anime.getPersonajes().stream())
                .max(Comparator.comparingInt(Personaje::getNivelPoder));

        model.addAttribute("personaje", personajeMasFuerte.orElse(null));

        return "vista5";
    }

}

