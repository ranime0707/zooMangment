package tn.esprit.gestionzoo.entities;

public class Main {
    public static void main(String[] args) {
        Aquatic dolphin = new Aquatic("Mammifère marin", "Dauphin", 8, true, "Mer");
        Terrestrial bear = new Terrestrial("Mammifère", "Ours", 5, true, 4);

        // Tests
        System.out.println("\n--- Test Aquatic ---");
        dolphin.eatMeat(Food.MEAT);
        dolphin.eatMeat(Food.PLANT);

        System.out.println("\n--- Test Terrestrial ---");
        bear.eatMeat(Food.MEAT);
        bear.eatPlant(Food.PLANT);
        bear.eatPlantAndMeet(Food.BOTH);
    }
}
