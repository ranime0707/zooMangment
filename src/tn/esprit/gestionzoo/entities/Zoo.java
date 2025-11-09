package tn.esprit.gestionzoo.entities;

public class Zoo {
    private String nom;
    private int capacite;
    private Animal[] animaux;
    private int nbAnimaux;

    // Constructeur
    public Zoo(String nom, int capacite) {
        this.nom = nom;
        this.capacite = capacite;
        this.animaux = new Animal[capacite];
        this.nbAnimaux = 0;
    }

    // Méthode pour ajouter un animal
    public void addAnimal(Animal animal) throws ZooFullException, InvalidAgeException {
        if (animal.getAge() < 0) {
            throw new InvalidAgeException("Âge invalide pour l’animal : " + animal.getName());
        }

        if (nbAnimaux >= capacite) {
            throw new ZooFullException("Le zoo est plein !");
        }

        animaux[nbAnimaux] = animal;
        nbAnimaux++;
    }

    // Getter du nombre d’animaux
    public int getNbAnimaux() {
        return nbAnimaux;
    }

    // Méthode d'affichage
    public void afficherAnimaux() {
        System.out.println("Animaux du zoo " + nom + " :");
        for (int i = 0; i < nbAnimaux; i++) {
            System.out.println("- " + animaux[i]);
        }
    }
}
