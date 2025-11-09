package tn.esprit.gestionzoo.entities;

public class Animal {
    private String nom;
    private String espece;
    private int age;

    // Constructeur
    public Animal(String nom, String espece, int age) {
        this.nom = nom;
        this.espece = espece;
        this.age = age;
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public String getEspece() {
        return espece;
    }

    public int getAge() {
        return age;
    }

    // Méthode d'affichage
    @Override
    public String toString() {
        return nom + " (" + espece + ", " + age + " ans)";
    }
}
