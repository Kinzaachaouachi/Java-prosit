public class Main {

    public static void main(String[] args) {

        Zoo zoo1 = new Zoo("My Zoo", "Tunis");
        Zoo zoo2 = new Zoo("Wild Zoo", "Sousse");

        Animal lion = new Animal("Mammal", "Simba", 5, true);
        Animal tiger = new Animal("Mammal", "Shera", 6, true);
        Animal snake = new Animal("Reptile", "Sly", 4, false);
        Animal parrot = new Animal("Bird", "Rio", 2, false);

        //ajout
        zoo1.addAnimal(lion);
        zoo1.addAnimal(tiger);
        zoo1.addAnimal(snake);
        zoo1.addAnimal(parrot);


        zoo1.addAnimal(lion);


        System.out.println("Animals in zoo1:");
        zoo1.displayAnimals();


        System.out.println("Index of Simba: " + zoo1.searchAnimal("Simba")); //recherche
        System.out.println("Index of Unknown: " + zoo1.searchAnimal("Unknown"));


        zoo1.removeAnimal("Sly"); //suppression
        System.out.println("After removal:");
        zoo1.displayAnimals();


        zoo2.addAnimal(new Animal("Mammal", "Bear", 8, true));

        Zoo biggerZoo = Zoo.compareZoo(zoo1, zoo2); //comparaison
        System.out.println("Zoo with more animals: " + biggerZoo.name);
    }
}
