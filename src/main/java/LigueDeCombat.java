import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LigueDeCombat {
    String nom;
    Set<Combatant> listeCombatant = new HashSet<>();
    List<Match> listeMatches = new ArrayList<>();

    public LigueDeCombat(List<Match> listeMatches, Set<Combatant> listeCombatant, String nom) {
        this.listeMatches = listeMatches;
        this.listeCombatant = listeCombatant;
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public Set<Combatant> getListeCombatant() {
        return listeCombatant;
    }

    public List<Match> getListeMatches() {
        return listeMatches;
    }
}
