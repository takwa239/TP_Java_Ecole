package ecole;

import java.util.ArrayList;

public class Cours {

    private String intitule;
    private Enseignant enseignantResponsable;
    private ArrayList<Etudiant> etudiants;

    // Constructeur
    public Cours(String intitule, Enseignant enseignantResponsable) {

        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;

        etudiants = new ArrayList<>();
    }

    // Ajouter un etudiant
    public void ajouterEtudiant(Etudiant e) {
        etudiants.add(e);
    }

    // Afficher le meilleur etudiant
    public void afficherMeilleurEtudiant() {

        if (etudiants.isEmpty()) {
            System.out.println("Aucun etudiant inscrit");
            return;
        }

        Etudiant meilleur = etudiants.get(0);

        for (Etudiant e : etudiants) {

            if (e.calculerMoyenne() >
                meilleur.calculerMoyenne()) {

                meilleur = e;
            }
        }

        System.out.println("Meilleur etudiant :");
        meilleur.afficherInfos();
    }
}
