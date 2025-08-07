import java.util.Date;

public class Match {
    private int id;
    private String nom;
    private Date date;
    private String endoit;
    private Combatant combatant1;
    private Combatant combatant2;
    private TypeMatch type;
    private int pointCombatant1;
    private int pointCombatant2;
    private LigueDeCombat ligeDeCombat;

    public Match(int id, String nom, Date date, String endoit, Combatant combatant1, Combatant combatant2, TypeMatch type , LigueDeCombat ligeDeCombat) {
        this.id = id;
        this.nom = nom;
        this.date = date;
        this.endoit = endoit;
        this.combatant1 = combatant1;
        this.combatant2 = combatant2;
        this.type = type;
        this.ligeDeCombat = ligeDeCombat;
    }

    private void terminer (){
        if (this.getType().equals("matchsAmicaux")) return;
        if (this.getType().equals("matchsOfficiels")){
          combatant1.setNombreDeCombat(combatant1.getNombreDeCombat()+1);
          combatant2.setNombreDeCombat(combatant2.getNombreDeCombat()+1);

          if (pointCombatant1 == pointCombatant2){
              return;
          } if (pointCombatant2 > pointCombatant1){
              combatant2.setNombreDeVictoir(combatant2.getNombreDeVictoir()+1);
            }
          if (pointCombatant2 < pointCombatant1){
              combatant1.setNombreDeVictoir(combatant1.getNombreDeVictoir()+1);
          }
        };
        if(this.getType().equals("matchsPourUnTitre")){
            combatant1.setNombreDeCombat(combatant1.getNombreDeCombat()+1);
            combatant2.setNombreDeCombat(combatant2.getNombreDeCombat()+1);
            combatant1.listeDeMatch.add(nom);
            combatant2.listeDeMatch.add(nom);

            if (pointCombatant1 == pointCombatant2){
                return;
            } if (pointCombatant2 > pointCombatant1){
                combatant2.setNombreDeVictoir(combatant2.getNombreDeVictoir()+1);
                String titre = "titre " + this.id;
                combatant2.ListeTitre.add(titre);
            }
            if (pointCombatant2 < pointCombatant1){
                combatant1.setNombreDeVictoir(combatant1.getNombreDeVictoir()+1);
                String titre = "titre " + this.id;
                combatant2.ListeTitre.add(titre);
            }
        }
    }

    public int getId() {
        return id;
    }

    public Date getDate() {
        return date;
    }

    public String getEndoit() {
        return endoit;
    }

    public Combatant getCombatant1() {
        return combatant1;
    }

    public Combatant getCombatant2() {
        return combatant2;
    }

    public TypeMatch getType() {
        return type;
    }
}
