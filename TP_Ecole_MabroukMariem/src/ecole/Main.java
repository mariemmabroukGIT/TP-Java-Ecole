package ecole;

public class Main{

    public static void main(String[] args){

        //Creation 2 étudiants
        Etudiant e1 = new Etudiant("Ben Ali", "Samir", "samir@isgb.tn", "E01");
        e1.ajouterNote(14);
        e1.ajouterNote(12);
        e1.ajouterNote(16);

        Etudiant e2 = new Etudiant("Mansour", "Ines", "ines@isgb.tn", "E02");
        e2.ajouterNote(10);
        e2.ajouterNote(15);

        //Création 2 enseignants
        Enseignant p1 = new Enseignant("Gharbi", "Mohamed", "gharbi@isgb.tn", "Java", 20);
        Enseignant p2 = new Enseignant("Hamdi", "Leila", "hamdi@isgb.tn", "Bases de donnees", 18);

        //Tableau type Personne question9
        Personne[] personnes = new Personne[4];
        personnes[0] = e1;
        personnes[1] = e2;
        personnes[2] = p1;
        personnes[3] = p2;

        // Parcours question10
        for (int i =0; i <personnes.length; i++){
            personnes[i].afficherInfos();
            System.out.println("--------------------------------------------------------");
        }
        Cours c = new Cours("Programmation Orientée Objet", p1);
        c.inscrire(e1);
        c.inscrire(e2);
        c.afficherMeilleurEtudiant();
    }
}

//QUESTION11
//Le tableau est déclaré de type Personne, mais chaque case contient un objet réel de type Etudiant ou Enseignant. 
//À l'exécution, Java appelle la version de afficherInfos() et getRole() qui correspond au type réel de l'objet,et non au type déclaré. 
// -> C'est le polymorphism: un meme appel produit un affichage différent selon l'objet.