package dao;

import model.Recette;
import java.util.ArrayList;
import java.util.List;

public class RecetteRepository {

    private static List<Recette> recettes = new ArrayList<>();
    private static int compteur = 1;

    public static void ajouter(String nom, String ingredients, String etapes) {
        recettes.add(new Recette(compteur++, nom, ingredients, etapes));
    }

    public static List<Recette> getToutes() {
        return recettes;
    }

    public static Recette getParId(int id) {
        for (Recette r : recettes) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    public static void supprimer(int id) {
        recettes.removeIf(r -> r.getId() == id);
    }

    public static List<Recette> rechercher(String nom) {
        List<Recette> resultats = new ArrayList<>();
        for (Recette r : recettes) {
            if (r.getNom().toLowerCase().contains(nom.toLowerCase())) {
                resultats.add(r);
            }
        }
        return resultats;
    }
}
