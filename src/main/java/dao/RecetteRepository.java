package dao;


import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import model.Recette;
import java.util.ArrayList;
import java.util.List;

public class RecetteRepository {

    private static final List<Recette> recettes = new CopyOnWriteArrayList<>();
    private static final AtomicInteger compteur = new AtomicInteger(1);

    public static void ajouter(String nom, String ingredients, String etapes) {
        recettes.add(new Recette(compteur.getAndIncrement(), nom, ingredients, etapes));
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
        if (nom == null || nom.isBlank()) {
            return new ArrayList<>(recettes);
        }
        for (Recette r : recettes) {
            if (r.getNom() != null && r.getNom().toLowerCase().contains(nom.trim().toLowerCase())) {
                resultats.add(r);
            }
        }
        return resultats;
    }
}
