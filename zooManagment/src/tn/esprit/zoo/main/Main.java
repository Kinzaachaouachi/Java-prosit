package tn.esprit.zoo.main;

import tn.esprit.zoo.entities.Animal;
import tn.esprit.zoo.entities.Zoo;

public class Main {

    public static void main(String[] args) {

        Zoo zoo1 = new Zoo("My Zoo", "Tunis");
        Zoo zoo2 = new Zoo("", "Sousse"); // test nom vide

        Animal lion = new Animal("Mammal", "Simba", 5, true);
        Animal tiger = new Animal("Mammal", "Shera", 6, true);
        Animal snake = new Animal("Reptile", "Sly", -3, false); // test âge négatif

        zoo1.addAnimal(lion);
        zoo1.addAnimal(tiger);
        zoo1.addAnimal(snake);

        zoo1.displayAnimals();

        System.out.println("Search Simba: " + zoo1.searchAnimal("Simba"));

        zoo1.removeAnimal("Shera");
        zoo1.displayAnimals();

        Zoo bigger = Zoo.compareZoo(zoo1, zoo2);
        System.out.println("Zoo with more animals: " + bigger.getName());
    }
}