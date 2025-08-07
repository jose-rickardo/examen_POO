import java.util.ArrayList;
import java.util.List;

public class Combatant {
    private String id;
    private String nom;
    private String prenom;
    private String nomDeCombattant;
    private int nombreDeCombat;
    private int nombreDeVictoir;
    private int NombreDeDefaite;
    public List<String> listeDeMatch;
    private float poid;
    public List<String> ListeTitre;
    private LigueDeCombat sonLigue;
    public Combatant(int id, String nom, String prenom, String nomDeCombattant, float poid) {
        this.id = String.valueOf(id);
        this.nom = nom;
        this.prenom = prenom;
        this.nomDeCombattant = nomDeCombattant;
        this.poid = poid;
        ListeTitre = new ArrayList<>();
    }

    public Combatant(String id, String nom, String prenom, String nomDeCombattant, int nombreDeCombat, int nombreDeVictoir, int nombreDeDefaite, float poid, LigueDeCombat sonLigue) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.nomDeCombattant = nomDeCombattant;
        this.nombreDeCombat = nombreDeCombat;
        this.nombreDeVictoir = nombreDeVictoir;
        NombreDeDefaite = nombreDeDefaite;
        this.poid = poid;
        this.sonLigue = sonLigue;
    }

    public void setNombreDeCombat(int nombreDeCombat) {
        this.nombreDeCombat = nombreDeCombat;
    }

    public void setNombreDeVictoir(int nombreDeVictoir) {
        this.nombreDeVictoir = nombreDeVictoir;
    }

    public void setNombreDeDefaite(int nombreDeDefaite) {
        NombreDeDefaite = nombreDeDefaite;
    }



    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNomDeCombattant() {
        return nomDeCombattant;
    }

    public int getNombreDeCombat() {
        return nombreDeCombat;
    }

    public int getNombreDeVictoir() {
        return nombreDeVictoir;
    }

    public int getNombreDeDefaite() {
        return NombreDeDefaite;
    }

    public float getPoid() {
        return poid;
    }

    public List<String> getListeTitre() {
        return ListeTitre;
    }

}
