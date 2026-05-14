package partie5;

import java.util.Map;
import java.util.TreeMap;

public class ClassementAuto {

    public static void main(String[] args) {


        TreeMap<Integer, String> etudiants = new TreeMap<>();
        etudiants.put(103, "Alice");
        etudiants.put( 98, "hasam");
        etudiants.put(115, "sir");
        etudiants.put( 87, "Diana");
        etudiants.put(201, "Jawad");
        etudiants.put( 55, "Omar");
        etudiants.put(132, "Khalid");

        System.out.println("=== Liste triée par numéro (TreeMap) ===");
        etudiants.forEach((num, nom) ->
                System.out.printf("  N°%3d  →  %s%n", num, nom));

        System.out.println("\n=== Premier et dernier étudiant ===");
        Map.Entry<Integer, String> premier = etudiants.firstEntry();
        Map.Entry<Integer, String> dernier  = etudiants.lastEntry();
        System.out.printf("  Premier : N°%d  →  %s%n", premier.getKey(), premier.getValue());
        System.out.printf("  Dernier : N°%d  →  %s%n", dernier.getKey(),  dernier.getValue());

        System.out.println("\n=== Étudiants avec numéro > 100 ===");
        etudiants.tailMap(101).forEach((num, nom) ->
                System.out.printf("  N°%3d  →  %s%n", num, nom));
    }
}
