package tn.esprit.gestionemploye;

import tn.esprit.gestionemploye.entities.Employe;
import tn.esprit.gestionemploye.services.SocieteArrayList;

public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(1, "Ali", "Ben Salah", "Informatique", 3);
        Employe e2 = new Employe(2, "Sami", "Trabelsi", "Finance", 2);
        Employe e3 = new Employe(3, "Mouna", "Gharbi", "Informatique", 1);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);

        System.out.println("Liste initiale :");
        societe.displayEmploye();

        System.out.println("\nRecherche par nom (Ali) : " + societe.rechercherEmploye("Ali"));
        System.out.println("Recherche par objet (e2) : " + societe.rechercherEmploye(e2));

        System.out.println("\nAprès tri par id :");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\nAprès tri par département et grade :");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();
    }
}
