package tn.esprit.gestionzoo.entities;

public class Terrestrial extends Animal implements Omnivore<Food> {

    private int nbrLegs;

    public Terrestrial(String family, String name, int age, boolean isMammal, int nbrLegs) {
        super(family, name, age, isMammal);
        this.nbrLegs = nbrLegs;
    }

    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT || meat == Food.BOTH) {
            System.out.println(getName() + " mange de la viande !");
        } else {
            System.out.println(getName() + " ne mange pas de plantes seulement.");
        }
    }

    @Override
    public void eatPlant(Food plant) {
        if (plant == Food.PLANT || plant == Food.BOTH) {
            System.out.println(getName() + " mange des plantes !");
        } else {
            System.out.println(getName() + " ne mange pas uniquement de la viande.");
        }
    }

    @Override
    public void eatPlantAndMeet(Food food) {
        if (food == Food.BOTH) {
            System.out.println(getName() + " mange de tout !");
        } else {
            System.out.println(getName() + " préfère " + food.toString().toLowerCase());
        }
    }

    @Override
    public String toString() {
        return super.toString() + " [Nombre de pattes=" + nbrLegs + "]";
    }
}
