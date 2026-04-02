package tn.esprit.zoo.exceptions;

public class InvalidAgeException extends Exception {
    public InvalidAgeException() {
        super("Âge invalide : l’âge ne peut pas être négatif.");
    }
}