package tn.esprit.zoo.main;

import tn.esprit.zoo.entities.*;

public class Main {

    public static void main(String[] args) {


        Aquatic aquatic = new Aquatic("Fish", "Nemo", 2, false, "Ocean");
        Terrestrial terrestrial = new Terrestrial("Mammal", "Lion", 5, true, 4);
        Dolphin dolphin = new Dolphin("Mammal", "Flipper", 6, true, "Sea", 35.5f);
        Penguin penguin = new Penguin("Bird", "Pingu", 4, false, "Antarctica", 50f);


        System.out.println(aquatic);
        System.out.println(terrestrial);
        System.out.println(dolphin);
        System.out.println(penguin);

        System.out.println("------------");


        aquatic.swim();
        dolphin.swim();
        penguin.swim();  
    }
}