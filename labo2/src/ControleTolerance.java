import java.util.Scanner;
public class ControleTolerance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double NOMINAL = 50.0;
        final double TOLERANCE = 0.05;
        double minimum = NOMINAL - TOLERANCE;
        double maximum = NOMINAL + TOLERANCE;
        System.out.print("Cote mesurée : ");
        double cote = scanner.nextDouble();
        double ecart = cote - NOMINAL;
        if (cote < minimum) {
            System.out.print("TROP COURT");
        } else if (cote > maximum) {
            System.out.print("TROP LONG");
        } else{
            System.out.print("CONFORME");}
            System.out.printf(" (écart : %+.2f mm)%n", ecart);
            scanner.close();

        }
        }




