import java.util.List;

public class Main {
    public static void main(String[] args) {

        SocieteArrayList societe = new SocieteArrayList();


        societe.ajouterEmploye(new Employe(3, "Cha", "Kinza", "IT", 2));
        societe.ajouterEmploye(new Employe(1, "Salhi", "Karim", "RH", 1));
        societe.ajouterEmploye(new Employe(2, "Nawar", "Leila", "IT", 1));

        System.out.println("Liste");
        societe.displayEmploye();


        societe.trierEmployeParId();
        System.out.println("\nTri par ID ");
        societe.displayEmploye();


        societe.trierEmployeParNomDepartementEtGrade();
        System.out.println("\n Tri par département et grade ");
        societe.displayEmploye();


        System.out.println("\nRecherche 'Salhi' : " + societe.rechercherEmploye("Salhi"));


        List<Employe> liste = societe.rechercherParDepartement("IT");
        System.out.println("\nEmployés du département IT :");
        for (Employe e : liste) {
            System.out.println(e);
        }
    }
}