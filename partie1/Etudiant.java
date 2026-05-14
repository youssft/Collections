package partie1;

public class Etudiant {
    private int id;
    private String nom;
    private double moyenne;

    public Etudiant(int id, String nom, double moyenne) {
        this.id = id;
        this.nom = nom;
        this.moyenne = moyenne;
    }

    public int getId()           { return id; }
    public String getNom()       { return nom; }
    public double getMoyenne()   { return moyenne; }
    public void setMoyenne(double moyenne) { this.moyenne = moyenne; }

    @Override
    public String toString() {
        return String.format("Etudiant{id=%d, nom='%s', moyenne=%.2f}", id, nom, moyenne);
    }
}
