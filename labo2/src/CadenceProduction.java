import java.util.Scanner;

public class CadenceProduction {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Pièces : ");
        int pieces = scanner.nextInt();

        System.out.print("Durée (min) : ");
        int minutes = scanner.nextInt();

        if (minutes == 0) {
            System.out.println("Erreur : durée égale à zéro");
        } else {
            double heures = minutes / 60.0;
            double cadence = pieces / heures;

            int caisses = pieces / 24;
            int reste = pieces % 24;

            System.out.printf("Cadence : %.1f pièces/h%n", cadence);
            System.out.printf("%d caisses pleines, %d pièces restantes%n", caisses, reste);
        }

        scanner.close();
    }
}