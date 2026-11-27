import javax.swing.text.ChangedCharSetException;
import java.util.*;

public class PlayList {
    private String nom;
    // association
    private List<Chanson> chansons;

    public PlayList(String nom) {
        this.nom = nom;
        this.chansons = new ArrayList<>();
    }

    public void ajouter(Chanson aRajouter) {
        if (aRajouter == null) {
            return;
        }

        chansons.add(aRajouter);
    }

    public void retirer(Chanson aEnlever) {
        if (aEnlever == null) {
            return;
        }

        chansons.remove(aEnlever);
    }

    public int dureeTotale() {
        int t = 0;

        for (Chanson c : chansons) {
            t += c.getDuree();
        }
        return t;

    }

    public void contient(Chanson aChercher) {

        if (chansons.contains(aChercher)) {
            System.out.println("Oui, elle est là");
        } else {
            System.out.println("La chanson n'est pas dans la Playlist");
        }
    }


    public Set<String> artistes(){
        Set<String> mesArtistes = new TreeSet<>();

        for (Chanson c : chansons){
            mesArtistes.add(c.getArtiste());
        }

        return  mesArtistes;
    }

    @Override
    public String toString() {
        int i = 1;

        String message = nom + "(" + chansons.size() + " Chansons, " + dureeTotale() + "s) \n";
        for (Chanson c : chansons) {
            message += i + " - " + c.toString() + "\n";
            i++;
        }
        return message;
    }
}
