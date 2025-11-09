package tn.esprit.gestionzoo.entities;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Zoo de Tunis", 3); // Capacité de 3 cages

        Animal a1 = new Animal("Lion", "Mammifère", 5);
        Animal a2 = new Animal("Tigre", "Mammifère", 4);
        Animal a3 = new Animal("Ours", "Mammifère", 3);
        Animal a4 = new Animal("Girafe", "Mammifère", 6);
        Animal a5 = new Animal("Singe", "Mammifère", -2); // âge négatif pour test

        try {
            zoo.addAnimal(a1);
            System.out.println("Nombre d’animaux : " + zoo.getNbAnimaux());

            zoo.addAnimal(a2);
            System.out.println("Nombre d’animaux : " + zoo.getNbAnimaux());

            zoo.addAnimal(a3);
            System.out.println("Nombre d’animaux : " + zoo.getNbAnimaux());

            // Essaie d’ajouter un 4ème animal (zoo plein)
            zoo.addAnimal(a4);
            System.out.println("Nombre d’animaux : " + zoo.getNbAnimaux());

            // Essaie d’ajouter un animal avec âge négatif
            zoo.addAnimal(a5);
            System.out.println("Nombre d’animaux : " + zoo.getNbAnimaux());

        } catch (ZooFullException e) {
            System.out.println("⚠️ Exception capturée : " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("⚠️ Exception capturée : " + e.getMessage());
        }

        zoo.afficherAnimaux();
    }
}
