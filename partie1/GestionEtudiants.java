package partie1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class GestionEtudiants {

    public static void main(String[] args) {

        // ── 1. Créer et remplir l'ArrayList ──────────────────────────────────
        ArrayList<Etudiant> etudiants = new ArrayList<>();
        etudiants.add(new Etudiant(1, "Youssef",   14.5));
        etudiants.add(new Etudiant(2, "said",     11.0));
        etudiants.add(new Etudiant(3, "hicham", 17.25));
        etudiants.add(new Etudiant(4, "Asmae",   9.75));
        etudiants.add(new Etudiant(5, "Amina",     13.0));
        System.out.println("=== Liste des étudiants ===");
        afficherListe(etudiants);

        System.out.println("\n=== Recherche par nom : 'Youssef' ===");
        Etudiant trouve = rechercherParNom(etudiants, "Youssef");
        System.out.println(trouve != null ? trouve : "Étudiant non trouvé.");

        System.out.println("\n=== Suppression de l'étudiant id=4 ===");
        supprimerParId(etudiants, 4);
        afficherListe(etudiants);

        System.out.println("\n=== Liste triée par moyenne croissante ===");
        etudiants.sort(Comparator.comparingDouble(Etudiant::getMoyenne));
        afficherListe(etudiants);

        System.out.println("\n=== Meilleure moyenne ===");
        Optional<Etudiant> meilleur = etudiants.stream()
                .max(Comparator.comparingDouble(Etudiant::getMoyenne));
        meilleur.ifPresent(e -> System.out.println("Meilleur étudiant : " + e));
    }

    private static void afficherListe(List<Etudiant> liste) {
        if (liste.isEmpty()) {
            System.out.println("  (liste vide)");
            return;
        }
        liste.forEach(e -> System.out.println("  " + e));
    }

    private static Etudiant rechercherParNom(List<Etudiant> liste, String nom) {
        for (Etudiant e : liste) {
            if (e.getNom().equalsIgnoreCase(nom)) {
                return e;
            }
        }
        return null;
    }

    private static void supprimerParId(List<Etudiant> liste, int id) {
        boolean supprime = liste.removeIf(e -> e.getId() == id);
        System.out.println(supprime
                ? "  Étudiant id=" + id + " supprimé."
                : "  Aucun étudiant avec id=" + id + ".");
    }
}
