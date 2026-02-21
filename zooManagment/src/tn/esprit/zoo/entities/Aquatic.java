package tn.esprit.zoo.entities;

import java.util.Objects;

public abstract class Aquatic extends Animal {

    protected String habitat;

    public Aquatic() {}

    public Aquatic(String family, String name, int age,
                   boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    // Instruction 26 → méthode abstraite
    public abstract void swim();

    // Instruction 31 → equals()
    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Aquatic aquatic = (Aquatic) obj;

        return age == aquatic.age &&
                Objects.equals(name, aquatic.name) &&
                Objects.equals(habitat, aquatic.habitat);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Aquatic{" +
                "habitat='" + habitat + '\'' +
                '}';
    }
}