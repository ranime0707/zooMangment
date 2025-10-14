package tn.esprit.gestionzoo.entities;

public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private static final int NBR_CAGES = 25;
    private int nbAnimals; // compteur d'animaux

    private Aquatic[] aquaticAnimals;
    private int nbAquatics; // compteur animaux aquatiques

    // Constructeur vide
    public Zoo() {
        this.animals = new Animal[NBR_CAGES];
        this.nbAnimals = 0;
        this.aquaticAnimals = new Aquatic[10];
        this.nbAquatics = 0;
    }

    // Constructeur avec nom et ville
    public Zoo(String name, String city) {
        this.animals = new Animal[NBR_CAGES];
        setName(name);
        this.city = city;
        this.nbAnimals = 0;
        this.aquaticAnimals = new Aquatic[10]; // ✅ instruction 25
        this.nbAquatics = 0;
    }

    public boolean addAquaticAnimal(Aquatic aquatic) {
        if (aquatic == null) return false;
        if (nbAquatics >= aquaticAnimals.length) return false;
        aquaticAnimals[nbAquatics] = aquatic;
        nbAquatics++;
        return true;
    }

    public void displayAquaticSwim() {
        if (nbAquatics == 0) {
            System.out.println("Aucun animal aquatique dans le zoo.");
        } else {
            System.out.println("\n--- Liste des animaux aquatiques qui nagent ---");
            for (int i = 0; i < nbAquatics; i++) {
                aquaticAnimals[i].swim();
            }
        }
    }

    public float maxPenguinSwimmingDepth() {
        float max = 0;
        for (int i = 0; i < nbAquatics; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                Penguin p = (Penguin) aquaticAnimals[i];
                if (p.getSwimmingDepth() > max) {
                    max = p.getSwimmingDepth();
                }
            }
        }
        return max;
    }

    public void displayNumberOfAquaticsByType() {
        int nbDolphins = 0;
        int nbPenguins = 0;

        for (int i = 0; i < nbAquatics; i++) {
            if (aquaticAnimals[i] instanceof Dolphin) nbDolphins++;
            if (aquaticAnimals[i] instanceof Penguin) nbPenguins++;
        }

        System.out.println("\n--- Nombre d'animaux aquatiques par type ---");
        System.out.println("Dauphins : " + nbDolphins);
        System.out.println("Pingouins : " + nbPenguins);
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            this.name = "Unnamed Zoo";
        } else {
            this.name = name;
        }
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getNbAnimals() { return nbAnimals; }

    public void displayZoo() {
        System.out.println("Zoo name: " + name + ", City: " + city +
                ", Cages: " + NBR_CAGES + ", Animals: " + nbAnimals);
    }

    public boolean addAnimal(Animal animal) {
        if (animal == null || animal.getName() == null) return false;
        if (isZooFull()) return false;
        for (int i = 0; i < nbAnimals; i++) {
            if (animals[i] != null && animals[i].getName().equals(animal.getName())) {
                return false;
            }
        }
        animals[nbAnimals] = animal;
        nbAnimals++;
        return true;
    }

    public void displayAnimals() {
        if (nbAnimals == 0) {
            System.out.println("No animals in the zoo.");
        } else {
            for (int i = 0; i < nbAnimals; i++) {
                animals[i].displayAnimal();
            }
        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < nbAnimals; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {
        if (animal == null || animal.getName() == null) return false;
        int index = searchAnimal(animal);
        if (index == -1) return false;
        for (int i = index; i < nbAnimals - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[nbAnimals - 1] = null;
        nbAnimals--;
        return true;
    }

    public boolean isZooFull() {
        return nbAnimals >= NBR_CAGES;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1 == null) return z2;
        if (z2 == null) return z1;
        return z1;
    }
}
