package tn.esprit.zoo.main;

import tn.esprit.zoo.entities.*;
import tn.esprit.zoo.exceptions.*;

public class Main {

    public static void main(String[] args) {

        Zoo zoo = new Zoo();

        Dolphin d1 = new Dolphin("Mammal","Flipper",5,true,"Sea",35.5f);
        Dolphin d2 = new Dolphin("Mammal","Blue",6,true,"Ocean",40f);

        Penguin p1 = new Penguin("Bird","Pingu",4,false,"Antarctica",50f);


        Penguin p2 = new Penguin("Bird","Error",-3,false,"Antarctica",60f);


        try {
            zoo.addAquaticAnimal(d1);
            System.out.println("✅ Animal ajouté");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Total: " + zoo.getAquaticCount());


        try {
            zoo.addAquaticAnimal(d2);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Total: " + zoo.getAquaticCount());


        try {
            zoo.addAquaticAnimal(p1);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Total: " + zoo.getAquaticCount());


        try {
            zoo.addAquaticAnimal(new Penguin("Bird","Extra",2,false,"Antarctica",30f));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Total: " + zoo.getAquaticCount());


        try {
            zoo.addAquaticAnimal(p2);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Total: " + zoo.getAquaticCount());

        System.out.println("\n--- AUTRES TESTS ---");

        zoo.swimAll();
        System.out.println("Max Penguin Depth: " + zoo.maxPenguinDepth());
        zoo.countByType();
    }
}