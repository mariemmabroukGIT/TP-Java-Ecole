package ecole;

public class Cours {

    private String intitule;
    private Enseignant responsable;
    private Etudiant[] inscrits;
    private int nbInscrits;

    public Cours(String intitule, Enseignant responsable) {
        this.intitule = intitule;
        this.responsable =responsable;
        inscrits = new Etudiant[30];
        nbInscrits= 0;
    }

    public String getIntitule(){
        return intitule;
    }

    public Enseignant getResponsable() {
        return responsable;
    }

    public void inscrire(Etudiant e) {
        if (nbInscrits < inscrits.length) {
            inscrits[nbInscrits] = e;
            nbInscrits++;
        }else System.out.println("Cours complet.");
    }

    // Question 13
    public void afficherMeilleurEtudiant() {
        if (nbInscrits == 0){
            System.out.println("Aucun etudiant inscrit.");
        }else{
            Etudiant meilleur = inscrits[0];
            for (int i = 1; i < nbInscrits; i++) {
                if (inscrits[i].calculerMoyenne() > meilleur.calculerMoyenne()) {
                    meilleur = inscrits[i];
                }
            }
            System.out.println("Cours : " + intitule + " | Responsable : " + responsable.getNom());
            System.out.println("Meilleur etudiant : " + meilleur.getPrenom() + " " + meilleur.getNom()
                    + " (moyenne : " + meilleur.calculerMoyenne() + ")");
        }
    }
}