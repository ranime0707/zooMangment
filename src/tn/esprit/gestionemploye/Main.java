package tn.esprit.gestionemploye;

import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        AffectationHashMap affectation = new AffectationHashMap();

        Employe e1 = new Employe(1, "Ali", "Ben Salah");
        Employe e2 = new Employe(2, "Sami", "Trabelsi");
        Employe e3 = new Employe(3, "Mouna", "Gharbi");

        Departement d1 = new Departement(10, "Informatique");
        Departement d2 = new Departement(20, "Finance");
        Departement d3 = new Departement(30, "RH");


        affectation.ajouterEmployeDepartement(e1, d1);
        affectation.ajouterEmployeDepartement(e2, d2);
        affectation.ajouterEmployeDepartement(e3, d3);

        System.out.println("---- Après premiers ajouts ----");
        affectation.afficherEmployesEtDepartements();


        System.out.println("\n---- Ajouter le même employé (e1) dans un autre département (d2) ----");
        affectation.ajouterEmployeDepartement(e1, d2); // remplace la valeur associée à e1
        affectation.afficherEmployesEtDepartements();
        System.out.println("Remarque : l'ancien département de e1 a été remplacé (HashMap écrase la valeur).");


        System.out.println("\n---- Supprimer e2 ----");
        boolean sup = affectation.supprimerEmploye(e2);
        System.out.println("Suppression e2 réussie ? " + sup);
        affectation.afficherEmployesEtDepartements();


        System.out.println("\n---- Supprimer e3 du département d3 (paire exacte) ----");
        boolean supPair = affectation.supprimerEmployeEtDepartement(e3, d3);
        System.out.println("Suppression paire e3-d3 réussie ? " + supPair);
        affectation.afficherEmployesEtDepartements();


        System.out.println("\n---- Afficher employés ----");
        affectation.afficherEmployes();
        System.out.println("\n---- Afficher départements ----");
        affectation.afficherDepartements();


        System.out.println("\n---- Recherches ----");
        System.out.println("Rechercher e1 ? " + affectation.rechercherEmploye(e1));
        System.out.println("Rechercher département d1 ? " + affectation.rechercherDepartement(d1));
        System.out.println("Rechercher département d2 ? " + affectation.rechercherDepartement(d2));


        System.out.println("\n---- Map triée par id d'employé (TreeMap) ----");
        affectation.ajouterEmployeDepartement(new Employe(5, "Zouheir", "K"), d1);
        affectation.ajouterEmployeDepartement(new Employe(4, "Aya", "M"), d2);
        var sorted = affectation.trierMap();
        sorted.forEach((emp, dep) -> System.out.println(emp + " => " + dep));
    }
}