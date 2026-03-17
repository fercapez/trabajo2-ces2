package com.ces.trabajo2.repositories;

import com.ces.trabajo2.models.Anime;
import com.ces.trabajo2.models.Personaje;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AnimeRepository {

    public static List<Anime> obtenerAnimes(){

        List<Anime> animes = new ArrayList<>();

        animes.add(new Anime("Naruto",720,"Pierrot",
                Arrays.asList(
                        new Personaje("Naruto","Rasengan",9000),
                        new Personaje("Sasuke","Sharingan",8800),
                        new Personaje("Sakura","Fuerza",7000)
                )));

        animes.add(new Anime("One Piece",1000,"Toei",
                Arrays.asList(
                        new Personaje("Luffy","Gomu Gomu",9500),
                        new Personaje("Zoro","Espadas",9200),
                        new Personaje("Nami","Clima",6000)
                )));

        animes.add(new Anime("Attack on Titan",90,"MAPPA",
                Arrays.asList(
                        new Personaje("Eren","Titan",9100),
                        new Personaje("Mikasa","Combate",8700),
                        new Personaje("Levi","Espadas",8900)
                )));

        animes.add(new Anime("Death Note",37,"Madhouse",
                Arrays.asList(
                        new Personaje("Light","Death Note",8000),
                        new Personaje("L","Inteligencia",8500)
                )));

        animes.add(new Anime("Dragon Ball",291,"Toei",
                Arrays.asList(
                        new Personaje("Goku","Kamehameha",9900),
                        new Personaje("Vegeta","Saiyan",9700)
                )));

        animes.add(new Anime("Jujutsu Kaisen",48,"MAPPA",
                Arrays.asList(
                        new Personaje("Itadori","Curse Energy",8500),
                        new Personaje("Gojo","Infinity",9800)
                )));

        animes.add(new Anime("Demon Slayer",55,"Ufotable",
                Arrays.asList(
                        new Personaje("Tanjiro","Respiracion Agua",8300),
                        new Personaje("Nezuko","Demon Power",8700)
                )));

        animes.add(new Anime("Tokyo Ghoul",48,"Pierrot",
                Arrays.asList(
                        new Personaje("Kaneki","Ghoul Power",8600)
                )));

        animes.add(new Anime("Fullmetal Alchemist",64,"Bones",
                Arrays.asList(
                        new Personaje("Edward","Alchemy",8400),
                        new Personaje("Alphonse","Armor",8200)
                )));

        animes.add(new Anime("Bleach",366,"Pierrot",
                Arrays.asList(
                        new Personaje("Ichigo","Bankai",9300)
                )));

        animes.add(new Anime("Chainsaw Man",24,"MAPPA",
                Arrays.asList(
                        new Personaje("Denji","Chainsaw",8800)
                )));

        animes.add(new Anime("Hunter x Hunter",148,"Madhouse",
                Arrays.asList(
                        new Personaje("Gon","Nen",8200),
                        new Personaje("Killua","Electricity",8500)
                )));

        animes.add(new Anime("Spy x Family",37,"Wit Studio",
                Arrays.asList(
                        new Personaje("Loid","Spy",8000),
                        new Personaje("Anya","Telepathy",7000)
                )));

        animes.add(new Anime("Cowboy Bebop",26,"Sunrise",
                new ArrayList<>()));

        animes.add(new Anime("Steins Gate",24,"White Fox",
                Arrays.asList(
                        new Personaje("Okabe","Scientist",7500)
                )));
        animes.add(new Anime("Black Clover",170,"Pierrot",
                Arrays.asList(
                        new Personaje("Asta","Anti Magic",8800),
                        new Personaje("Yuno","Wind Magic",8700)
                )));

        animes.add(new Anime("My Hero Academia",138,"Bones",
                Arrays.asList(
                        new Personaje("Deku","One For All",9100),
                        new Personaje("Bakugo","Explosion",8900)
                )));

        animes.add(new Anime("Code Geass",50,"Sunrise",
                Arrays.asList(
                        new Personaje("Lelouch","Geass",9000)
                )));

        animes.add(new Anime("Sword Art Online",96,"A-1 Pictures",
                Arrays.asList(
                        new Personaje("Kirito","Dual Blades",8700),
                        new Personaje("Asuna","Sword Skill",8600)
                )));

        animes.add(new Anime("Vinland Saga",48,"Wit Studio",
                Arrays.asList(
                        new Personaje("Thorfinn","Combat",8500)
                )));

        return animes;
    }
}
