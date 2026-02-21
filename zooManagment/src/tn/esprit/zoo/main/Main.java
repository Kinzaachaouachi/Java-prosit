package tn.esprit.zoo.main;

import tn.esprit.zoo.entities.*;

public class Main {

    public static void main(String[] args) {

        Zoo zoo = new Zoo();

        Dolphin d1 = new Dolphin("Mammal","Flipper",5,true,"Sea",35.5f);
        Dolphin d2 = new Dolphin("Mammal","Blue",6,true,"Ocean",40f);

        Penguin p1 = new Penguin("Bird","Pingu",4,false,"Antarctica",50f);
        Penguin p2 = new Penguin("Bird","Pingo",3,false,"Antarctica",60f);

        zoo.addAquaticAnimal(d1);
        zoo.addAquaticAnimal(d2);
        zoo.addAquaticAnimal(p1);
        zoo.addAquaticAnimal(p2);

        System.out.println("Swim All ");
        zoo.swimAll();

        System.out.println("Max Penguin Depth: " + zoo.maxPenguinDepth());

        zoo.countByType();

        // Test equals()
        Dolphin d3 = new Dolphin("Mammal","Flipper",5,true,"Sea",30f);

        System.out.println("d1 equals d3? " + d1.equals(d3));
    }
}