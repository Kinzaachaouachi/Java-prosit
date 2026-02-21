package tn.esprit.zoo.entities;

public class Zoo {

    private Aquatic[] aquaticAnimals = new Aquatic[10];
    private int aquaticCount = 0;

    // Instruction 25
    public boolean addAquaticAnimal(Aquatic aquatic) {

        if (aquaticCount >= aquaticAnimals.length) {
            System.out.println("Aquatic zoo is full ");
            return false;
        }

        aquaticAnimals[aquaticCount] = aquatic;
        aquaticCount++;
        return true;
    }

    // Instruction 26
    public void swimAll() {
        for (int i = 0; i < aquaticCount; i++) {
            aquaticAnimals[i].swim();
        }
    }

    // Instruction 27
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

    // Instruction 28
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
}