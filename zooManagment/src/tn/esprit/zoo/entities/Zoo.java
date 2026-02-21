package tn.esprit.zoo.entities;

public class Zoo {

    public static final int MAX_ANIMALS = 25;

    private Animal[] animals;
    private String name;
    private String city;
    private int nbrAnimals;

    // Constructeur avec validation
    public Zoo(String name, String city) {

        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Zoo name cannot be empty ");
            this.name = "Default Zoo";
        }

        this.city = city;
        this.animals = new Animal[MAX_ANIMALS];
        this.nbrAnimals = 0;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getNbrAnimals() {
        return nbrAnimals;
    }

    public boolean addAnimal(Animal animal) {

        if (isZooFull()) {
            System.out.println("Zoo is full ");
            return false;
        }

        if (searchAnimal(animal.getName()) != -1) {
            System.out.println("Animal already exists ");
            return false;
        }

        animals[nbrAnimals] = animal;
        nbrAnimals++;
        return true;
    }

    public void displayAnimals() {
        if (nbrAnimals == 0) {
            System.out.println("No animals in the zoo.");
            return;
        }

        for (int i = 0; i < nbrAnimals; i++) {
            System.out.println(animals[i]);
        }
    }

    public int searchAnimal(String name) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].getName().equals(name)) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(String name) {
        int index = searchAnimal(name);

        if (index == -1) {
            return false;
        }

        for (int i = index; i < nbrAnimals - 1; i++) {
            animals[i] = animals[i + 1];
        }

        animals[nbrAnimals - 1] = null;
        nbrAnimals--;
        return true;
    }

    public boolean isZooFull() {
        return nbrAnimals >= MAX_ANIMALS;
    }

    public static Zoo compareZoo(Zoo z1, Zoo z2) {
        if (z1.nbrAnimals > z2.nbrAnimals) {
            return z1;
        } else {
            return z2;
        }
    }

    @Override
    public String toString() {
        return "Zoo{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrAnimals=" + nbrAnimals +
                '}';
    }
}