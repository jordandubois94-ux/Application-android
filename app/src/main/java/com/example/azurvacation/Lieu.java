package com.example.azurvacation;

import java.util.ArrayList;
import java.util.List;

//Classe modèle représentant un lieu à visiter dans l'application.
public class Lieu {

    private String nom;
    private String pays;
    private String ville;
    private String description;
    private String note;
    private int imageResId;

    public Lieu(String nom, String pays, String ville, String description, String note, int imageResId) {
        this.nom = nom;
        this.pays = pays;
        this.ville = ville;
        this.description = description;
        this.note = note;
        this.imageResId = imageResId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    //Génère et retourne une liste de 5 lieux d'exemple pour tester l'application.
    public static List<Lieu> getExemplesLieux() {
        List<Lieu> liste = new ArrayList<>();

        liste.add(new Lieu(
                "Tour Eiffel",
                "France",
                "Paris",
                "Monument emblématique de Paris",
                "À visiter de nuit pour voir les illuminations.",
                R.mipmap.ic_launcher
        ));

        liste.add(new Lieu(
                "Mont Fuji",
                "Japon",
                "Fujinomiya",
                "Plus haut sommet du Japon.",
                "Prévoir de bonnes chaussures de randonnée.",
                R.mipmap.ic_launcher
        ));

        liste.add(new Lieu(
                "Colisée",
                "Italie",
                "Rome",
                "Plus grand amphithéâtre jamais construit dans l'Empire romain.",
                "Réserver les billets à l'avance.",
                R.mipmap.ic_launcher
        ));

        liste.add(new Lieu(
                "Sagrada Família",
                "Espagne",
                "Barcelone",
                "Basilique conçue par l'architecte Antoni Gaudí.",
                "Monter dans une des tours pour la vue.",
                R.mipmap.ic_launcher
        ));

        liste.add(new Lieu(
                "Chutes du Niagara",
                "Canada",
                "Niagara Falls",
                "Ensemble de trois chutes d'eau spectaculaires à la frontière américano-canadienne.",
                "Prendre le bateau pour approcher les chutes.",
                R.mipmap.ic_launcher
        ));

        return liste;
    }
}