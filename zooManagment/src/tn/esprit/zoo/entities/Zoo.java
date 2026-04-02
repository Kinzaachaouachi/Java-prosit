package tn.esprit.zoo.entities;

import tn.esprit.zoo.exceptions.*;

public class Zoo {

    private Aquatic[] aquaticAnimals = new Aquatic[3];
    private int aquaticCount = 0;


    public void addAquaticAnimal(Aquatic aquatic)
            throws ZooFullException, InvalidAgeException {


        if (aquatic.getAge() < 0) {
            throw new InvalidAgeException();
        }


        if (aquaticCount >= aquaticAnimals.length) {
            throw new ZooFullException();
        }

        aquaticAnimals[aquaticCount] = aquatic;
        aquaticCount++;
    }


    public void swimAll() {
        for (int i = 0; i < aquaticCount; i++) {
            aquaticAnimals[i].swim();
        }
    }

    public float maxPenguinDepth() {
        float max = 0;

        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                Penguin p = (Penguin) aquaticAnimals[i];
                if (p.swimmingDepth > max) {
                    max = p.swimmingDepth;
                }
            }
        }
        return max;
    }

    public void countByType() {
        int dolphinCount = 0;
        int penguinCount = 0;

        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] instanceof Dolphin)
                dolphinCount++;
            else if (aquaticAnimals[i] instanceof Penguin)
                penguinCount++;
        }

        System.out.println("Number of Dolphins: " + dolphinCount);
        System.out.println("Number of Penguins: " + penguinCount);
    }

    public int getAquaticCount() {
        return aquaticCount;
    }
}