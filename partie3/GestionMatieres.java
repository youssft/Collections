package partie3;

import java.util.HashSet;
import java.util.TreeSet;

public class GestionMatieres {

    public static void main(String[] args) {

        // ── 1. Ajouter plusieurs matières dans un HashSet ─────────────────────
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("Mathématiques");
        hashSet.add("Informatique");
        hashSet.add("Physique");
        hashSet.add("Anglais");
        hashSet.add("Algorithmique");
        hashSet.add("Bases de données");

    
        System.out.println("=== Tentative d'ajout d'un doublon ===");
        boolean ajoutOk = hashSet.add("Informatique");   
        System.out.println("  'Informatique' ajouté à nouveau ? " + ajoutOk);
        System.out.println("  Taille du HashSet : " + hashSet.size() + " (inchangée)");

        
        System.out.println("\n=== Matières dans le HashSet (ordre quelconque) ===");
        hashSet.forEach(m -> System.out.println("  - " + m));

        
        TreeSet<String> treeSet = new TreeSet<>(hashSet);

       
        System.out.println("\n=== Matières triées alphabétiquement (TreeSet) ===");
        treeSet.forEach(m -> System.out.println("  - " + m));

        
        System.out.println("\n  Première matière : " + treeSet.first());
        System.out.println("  Dernière matière  : " + treeSet.last());
    }
}
