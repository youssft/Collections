package partie4;

import java.util.HashMap;
import java.util.Map;
import java.util.OptionalDouble;

public class GestionNotes {

    public static void main(String[] args) {

        
        HashMap<String, Double> notes = new HashMap<>();
        notes.put("Asaid",   14.5);
        notes.put("Brahim",     11.0);
        notes.put("shopie", 17.25);
        notes.put("Aicah",    9.75);
        notes.put("Salma",     13.0);

        
        System.out.println("=== Notes des étudiants ===");
        afficherNotes(notes);

     
        System.out.println("\n=== Recherche de la note de 'shopie' ===");
        Double note = notes.get("shopie");
        System.out.println(note != null
                ? "  shopie : " + note
                : "  Étudiant introuvable.");

        System.out.println("\n=== Modification : aicha passe de " + notes.get("aicha") + " à 12.5 ===");
        notes.put("aicha", 12.5);
        System.out.println("  Nouvelle note de aicha : " + notes.get("aicha"));

        System.out.println("\n=== Suppression de 'Brahim' ===");
        notes.remove("Brahim");
        System.out.println("  Liste après suppression :");
        afficherNotes(notes);

      
        System.out.println("\n=== Moyenne générale de la classe ===");
        OptionalDouble moyenne = notes.values().stream()
                .mapToDouble(Double::doubleValue)
                .average();
        moyenne.ifPresent(m -> System.out.printf("  Moyenne : %.2f%n", m));
    }

    private static void afficherNotes(Map<String, Double> notes) {
        notes.forEach((nom, note) ->
                System.out.printf("  %-10s : %.2f%n", nom, note));
    }
}
