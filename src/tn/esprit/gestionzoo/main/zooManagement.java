package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class zooManagement {
    public static void main(String[] args) {

        Zoo myZoo = new Zoo("Belvedaire", "Tunis");

        Dolphin dolphin1 = new Dolphin("Sea", 25.5f);
        Dolphin dolphin2 = new Dolphin("Ocean", 28.3f);
        Penguin penguin1 = new Penguin("Antarctica", 30.0f);
        Penguin penguin2 = new Penguin("Arctic", 27.5f);

        myZoo.addAquaticAnimal(dolphin1);
        myZoo.addAquaticAnimal(dolphin2);
        myZoo.addAquaticAnimal(penguin1);
        myZoo.addAquaticAnimal(penguin2);

        myZoo.displayAquaticSwim();

        System.out.println("\nProfondeur maximale de nage des pingouins : " + myZoo.maxPenguinSwimmingDepth());

        myZoo.displayNumberOfAquaticsByType();

        Penguin penguin3 = new Penguin("Antarctica", 30.0f);
        penguin3.setName("Pingu");
        penguin1.setName("Pingu");
        penguin1.setAge(5);
        penguin3.setAge(5);

        System.out.println("\nLes deux pingouins sont-ils identiques ? " + penguin1.equals(penguin3));
    }
}
