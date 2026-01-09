package model;

public class Recette {

    private int id;
    private String nom;
    private String ingredients;
    private String etapes;

    public Recette(int id, String nom, String ingredients, String etapes) {
        this.id = id;
        this.nom = nom;
        this.ingredients = ingredients;
        this.etapes = etapes;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getIngredients() {
        return ingredients;
    }

    public String getEtapes() {
        return etapes;
    }
}
