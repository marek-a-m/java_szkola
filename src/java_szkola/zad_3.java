import java.util.Scanner;

/**
 * Zadanie 3: Interaktywne wprowadzanie danych studenta
 */
public class zad_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Wprowadz dane studenta ===");

        System.out.print("Podaj imie: ");
        String imie = scanner.nextLine();

        System.out.print("Podaj nazwisko: ");
        String nazwisko = scanner.nextLine();

        System.out.print("Podaj numer albumu: ");
        int numerAlbumu = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Podaj kierunek studiow: ");
        String kierunek = scanner.nextLine();

        System.out.print("Podaj rok studiow: ");
        int rokStudiow = scanner.nextInt();

        System.out.println();
        System.out.println("=== Wprowadzone dane studenta ===");
        System.out.println("Imie: " + imie);
        System.out.println("Nazwisko: " + nazwisko);
        System.out.println("Numer albumu: " + numerAlbumu);
        System.out.println("Kierunek: " + kierunek);
        System.out.println("Rok studiow: " + rokStudiow);

        scanner.close();
    }
}
