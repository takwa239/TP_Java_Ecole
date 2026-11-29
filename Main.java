package ecole;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant(
            "Ali", "Ben Salah", "ali@gmail.com", "E001"
        );

        e1.ajouterNote(15);
        e1.ajouterNote(17);

        Etudiant e2 = new Etudiant(
            "Sara", "Trabelsi", "sara@gmail.com", "E002"
        );

        e2.ajouterNote(12);
        e2.ajouterNote(14);

        Enseignant p1 = new Enseignant(
            "Ahmed", "Mansour", "ahmed@gmail.com",
            "Informatique", 20
        );

        Enseignant p2 = new Enseignant(
            "Amira", "Khalil", "amira@gmail.com",
            "Mathematiques", 18
        );

        Personne[] personnes = {e1, e2, p1, p2};

        for (Personne p : personnes) {
            System.out.println("----------------------");
            p.afficherInfos();
        }
       
        Cours cours = new Cours("Java POO", p1);

        // Inscription des etudiants
        cours.ajouterEtudiant(e1);
        cours.ajouterEtudiant(e2);

        // Afficher le meilleur etudiant
        cours.afficherMeilleurEtudiant();
    }
 
}
