public class Zoo {

    public static final int MAX_ANIMALS = 25;

    Animal[] animals;
    String name;
    String city;
    int nbrAnimals;

    // Constructeur
    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.animals = new Animal[MAX_ANIMALS];
        this.nbrAnimals = 0;
    }


    public boolean addAnimal(Animal animal) {

        if (isZooFull()) {
            System.out.println("Zoo is full ");
            return false;
        }

        if (searchAnimal(animal.name) != -1) {
            System.out.println("Animal exist");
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
            if (animals[i].name.equals(name)) {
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
}
