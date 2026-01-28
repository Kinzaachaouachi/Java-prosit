import java.util.Scanner;

public class zooManagment {

    int nbrCages = 20;
    String zooName = "my zoo";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        zooManagment zoo = new zooManagment();

        System.out.print("Donner le nom du zoo : ");
        zoo.zooName = scanner.nextLine();

        System.out.print("Donner le nombre de cages : ");
        zoo.nbrCages = scanner.nextInt();

        if (zoo.zooName.isEmpty()) {
            System.out.println("Le nom du zoo ne doit pas être vide");
            return;
        }

        if (zoo.nbrCages <= 0) {
            System.out.println("Le nombre de cages doit être positif");
            return;
        }

        System.out.println(
                " " + zoo.zooName + " comporte " + zoo.nbrCages + " cages"
        );
    }
}
