import java.util.Objects;

public class Chanson {
    private final String titre;
    private final String artiste;
    private final int duree;

    public Chanson(String titre, String artiste, int duree) {
        this.titre = titre;
        this.artiste = artiste;
        this.duree = duree;
    }

    public String getTitre() {
        return titre;
    }

    public String getArtiste() {
        return artiste;
    }

    public int getDuree() {
        return duree;
    }

    @Override
    public String toString(){
        return titre + " - " + artiste + "( "+duree +" s)";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Chanson autre = (Chanson) o;
        return this.titre.equalsIgnoreCase(autre.titre) && this.artiste.equalsIgnoreCase(autre.artiste);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titre, artiste, duree);
    }
}
