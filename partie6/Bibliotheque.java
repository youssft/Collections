package partie6;

import java.util.*;

public class Bibliotheque {

    // ── Structures de données ─────────────────────────────────────────────────
    private ArrayList<Livre>           catalogue    = new ArrayList<>();
    private HashSet<String>            categories   = new HashSet<>();
    // étudiant → ISBN du livre emprunté
    private HashMap<String, String>    emprunts     = new HashMap<>();

    // ── Initialisation ────────────────────────────────────────────────────────
    private void initialiser() {
        // Livres
        catalogue.add(new Livre("978-0-13-110362-7", "Java book", "Keven", 1978));
        catalogue.add(new Livre("978-0-13-468599-1", "web Code",                 "Robert C. Martin",    2008));
        catalogue.add(new Livre("978-2-07-036822-8", "Le Petit Prince",            "Antoine de S.-Exupéry", 1943));
        catalogue.add(new Livre("978-0-06-112008-4", "how to be ",      "Harper Lee",          1960));
        catalogue.add(new Livre("978-0-7432-7356-5", "The van of car ",          "Dan Brown",           2003));

        // Catégories
        categories.addAll(Arrays.asList("Informatique", "Littérature", "Science-fiction",
                                        "Historique", "Policier", "Informatique")); // doublon volontaire

        // Emprunts
        emprunts.put("Alice",   "978-0-13-468599-1");
        emprunts.put("brahim",     "978-0-13-110362-7");
        emprunts.put("Chaima", "978-2-07-036822-8");
    }

    // ── 1. Afficher tous les livres disponibles (non empruntés) ───────────────
    private void afficherLivresDisponibles() {
        Set<String> isbnEmpruntes = new HashSet<>(emprunts.values());
        System.out.println("\n=== Livres disponibles ===");
        boolean aucun = true;
        for (Livre l : catalogue) {
            if (!isbnEmpruntes.contains(l.getIsbn())) {
                System.out.println("  " + l);
                aucun = false;
            }
        }
        if (aucun) System.out.println("  (aucun livre disponible)");
    }

    // ── 2. Rechercher un livre par titre (partiel, insensible à la casse) ─────
    private Livre rechercherParTitre(String motCle) {
        for (Livre l : catalogue) {
            if (l.getTitre().toLowerCase().contains(motCle.toLowerCase())) {
                return l;
            }
        }
        return null;
    }

    // ── 3. Supprimer un livre par ISBN ─────────────────────────────────────────
    private boolean supprimerParIsbn(String isbn) {
        return catalogue.removeIf(l -> l.getIsbn().equals(isbn));
    }

    // ── 4. Rapport final ──────────────────────────────────────────────────────
    private void afficherRapport() {
        
        System.out.println("║           RAPPORT DE LA BIBLIOTHÈQUE             ║");
        

        // Catalogue complet
        System.out.println("\n── Catalogue (" + catalogue.size() + " livre(s)) ──");
        catalogue.forEach(l -> System.out.println("  " + l));

        // Catégories (TreeSet pour tri alphabétique)
        TreeSet<String> catTriees = new TreeSet<>(categories);
        System.out.println("\n── Catégories disponibles (" + catTriees.size() + ") ──");
        catTriees.forEach(c -> System.out.println("  • " + c));

        // Emprunts en cours
        System.out.println("\n── Emprunts en cours (" + emprunts.size() + ") ──");
        emprunts.forEach((etudiant, isbn) -> {
            catalogue.stream()
                     .filter(l -> l.getIsbn().equals(isbn))
                     .findFirst()
                     .ifPresent(l -> System.out.printf(
                             "  %-10s → \"%s\"%n", etudiant, l.getTitre()));
        });

        // Livres disponibles
        afficherLivresDisponibles();
    }

    // ── main ──────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        Bibliotheque bib = new Bibliotheque();
        bib.initialiser();

        // Démonstration de recherche
        System.out.println("=== Recherche : 'clean' ===");
        Livre resultat = bib.rechercherParTitre("clean");
        System.out.println(resultat != null ? "  Trouvé : " + resultat : "  Non trouvé.");

        // Démonstration de suppression
        System.out.println("\n=== Suppression : ISBN 978-0-06-112008-4 ===");
        boolean ok = bib.supprimerParIsbn("978-0-06-112008-4");
        System.out.println(ok ? "  Livre supprimé." : "  ISBN introuvable.");

        // Rapport final complet
        bib.afficherRapport();
    }
}
