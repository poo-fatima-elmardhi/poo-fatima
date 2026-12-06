import java.util.Scanner;

public class MenuConsole {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean enMarche = false;
        int choix;

        do {
            System.out.println("1. Démarrer");
            System.out.println("2. Arrêter");
            System.out.println("3. État");
            System.out.println("0. Quitter");

            System.out.print("Choix : ");
            choix = scanner.nextInt();

            switch (choix) {
                case 1 -> {
                    enMarche = true;
                    System.out.println("Machine démarrée");
                }

                case 2 -> {
                    enMarche = false;
                    System.out.println("Machine arrêtée");
                }

                case 3 -> {
                    if (enMarche) {
                        System.out.println("Machine en marche");
                    } else {
                        System.out.println("Machine à l'arrêt");
                    }
                }

                case 0 -> System.out.println("Au revoir");

                default -> System.out.println("Choix invalide");
            }

        } while (choix != 0);

        scanner.close();
    }
}