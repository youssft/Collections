package partie6;

public class Livre {
    private String isbn;
    private String titre;
    private String auteur;
    private int annee;

    public Livre(String isbn, String titre, String auteur, int annee) {
        this.isbn   = isbn;
        this.titre  = titre;
        this.auteur = auteur;
        this.annee  = annee;
    }

    public String getIsbn()   { return isbn; }
    public String getTitre()  { return titre; }
    public String getAuteur() { return auteur; }
    public int    getAnnee()  { return annee; }

    @Override
    public String toString() {
        return String.format("Livre{isbn='%s', titre='%s', auteur='%s', annee=%d}",
                isbn, titre, auteur, annee);
    }
}
