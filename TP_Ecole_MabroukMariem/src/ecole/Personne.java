package ecole;

public abstract class Personne{

    // Attributs privés Q3
    private String nom;
    private String prenom;
    private String email;

    // Constructeur
    public Personne(String nom, String prenom, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    // Getters
    public String getNom(){
        return nom;
    }

    public String getPrenom(){
        return prenom;
    }

    public String getEmail(){
        return email;
    }

    // Méthode abstraite Q4
    public abstract String getRole();

    //Q5
    public void afficherInfos() {
        System.out.println("Role : " + getRole());
        System.out.println("Nom : " + nom + " | Prenom : " + prenom + " | Email : " + email);
    }
}