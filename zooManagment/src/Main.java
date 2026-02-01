public class Main {

    public static void main(String[] args) {

        Animal lion = new Animal("Feline", "Simba", 2, true);
        Animal eagle = new Animal("Bird", "Sky", 5, false);


        Zoo myZoo = new Zoo("My Zoo", "Tunis", 10);


        myZoo.displayZoo();

        System.out.println("------------");

        System.out.println(myZoo);
        System.out.println(lion);
        System.out.println(eagle);
    }
}
