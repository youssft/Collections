package partie2;

import java.util.LinkedList;

// ── Classe Client ─────────────────────────────────────────────────────────────
class Client {
    private int numero;
    private String nom;

    public Client(int numero, String nom) {
        this.numero = numero;
        this.nom = nom;
    }

    public int getNumero() { return numero; }
    public String getNom() { return nom; }

    @Override
    public String toString() {
        return String.format("Client{n°%d, nom='%s'}", numero, nom);
    }
}

// ── Classe principale ─────────────────────────────────────────────────────────
public class FileAttente {

    public static void main(String[] args) {

        LinkedList<Client> file = new LinkedList<>();

        // ── 1. Ajouter des clients ────────────────────────────────────────────
        file.add(new Client(101, "Martin"));
        file.add(new Client(102, "Sophie"));
        file.add(new Client(103, "Karim"));
        file.add(new Client(104, "Lucie"));

        // ── 2. Afficher la file ───────────────────────────────────────────────
        System.out.println("=== File d'attente initiale ===");
        afficherFile(file);

        // ── 3. Servir le premier client ───────────────────────────────────────
        System.out.println("\n=== Service du premier client ===");
        Client servi = file.poll();   // retire et retourne le premier élément
        System.out.println("  Client servi : " + servi);
        System.out.println("  File restante :");
        afficherFile(file);

        // ── 4. Ajouter un nouveau client en fin de file ───────────────────────
        System.out.println("\n=== Arrivée d'un nouveau client ===");
        file.addLast(new Client(105, "Youssef"));
        System.out.println("  Nouveau client ajouté.");
        afficherFile(file);

        // ── 5. Afficher le client en tête de file ─────────────────────────────
        System.out.println("\n=== Client en tête de file ===");
        Client tete = file.peek();    // consulte sans retirer
        System.out.println("  Prochain client : " + tete);
    }

    /** Affiche tous les clients de la file avec leur position. */
    private static void afficherFile(LinkedList<Client> file) {
        if (file.isEmpty()) {
            System.out.println("  (file vide)");
            return;
        }
        int pos = 1;
        for (Client c : file) {
            System.out.println("  [" + pos++ + "] " + c);
        }
    }
}
