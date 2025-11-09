package tn.esprit.gestionzoo.entities;

public class Aquatic extends Animal implements Carnivore<Food> {

    private String habitat;

    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT) {
            System.out.println(getName() + " mange de la viande !");
        } else {
            System.out.println(getName() + " ne mange pas de " + meat.toString().toLowerCase());
        }
    }

    @Override
    public String toString() {
        return super.toString() + " [Habitat=" + habitat + "]";
    }
}
