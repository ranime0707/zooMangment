package tn.esprit.gestionzoo.entities;

public abstract class Aquatic extends Animal { // ✅ Devient abstract (Instr. 28)
    protected String habitat;

    public Aquatic() {}

    public Aquatic(String habitat) {
        this.habitat = habitat;
    }

    @Override
    public String toString() {
        return "Aquatic{habitat='" + habitat + "'}";
    }

    // ✅ Instruction 28 : méthode abstraite
    public abstract void swim();

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    // ✅ Instruction 31 : equals()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Aquatic)) return false;
        Aquatic other = (Aquatic) obj;

        return this.getName().equals(other.getName())
                && this.getAge() == other.getAge()
                && ((this.habitat == null && other.habitat == null)
                || (this.habitat != null && this.habitat.equals(other.habitat)));
    }
}
