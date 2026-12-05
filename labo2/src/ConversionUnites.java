import java.util.Scanner;
public class ConversionUnites {
    public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);
   System.out.print("Pression (bar) : ");
  double pression = scanner.nextDouble();
  double resultat = pression * 14.5038;
  System.out.printf("%.2f bar = %.2f psi%n", pression, resultat);
  System.out.print("Température (°c) : ");
  double temperature = scanner.nextDouble();
  double fahrenheit = temperature * 9.0 / 5 + 32;
  double kelvin = temperature + 273.15;
        System.out.printf("%.2f °C = %.2f °F = %.2f K%n", temperature, fahrenheit, kelvin);
    }
}
