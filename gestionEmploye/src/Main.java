public class Main {
    public static void main(String[] args) {

        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(3, "Kinza", "Cha", "IT", 2);
        Employe e2 = new Employe(1, "Sami", "Karim", "RH", 1);
        Employe e3 = new Employe(2, "Nour", "Leila", "IT", 1);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);

        System.out.println(" Liste initiale ");
        societe.displayEmploye();

        societe.trierEmployeParId();
        System.out.println("\nTri par ID ");
        societe.displayEmploye();


        societe.trierEmployeParNomDepartementEtGrade();
        System.out.println("\n Tri par Département / Grade / Nom ");
        societe.displayEmploye();

        System.out.println("\nTest recherche objet : " +
                societe.rechercherEmploye(new Employe(3, "Kinza", "Cha", "", 0)));
    }
}