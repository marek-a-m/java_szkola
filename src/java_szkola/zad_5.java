import java.util.Scanner;

/**
 * Zadanie 5: Konwersje typow danych
 */
public class zad_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Wprowadzanie wartosci
        System.out.print("Podaj liczbe double: ");
        double doubleValue = scanner.nextDouble();

        System.out.print("Podaj liczbe int: ");
        int intValue = scanner.nextInt();

        System.out.print("Podaj znak char: ");
        char charValue = scanner.next().charAt(0);

        System.out.print("Podaj wartosc boolean (true/false): ");
        boolean boolValue = scanner.nextBoolean();

        // Konwersje
        System.out.println("\n=== Wyniki konwersji ===");

        // 1. double na int
        int doubleToInt = (int) doubleValue;
        System.out.println("1. double -> int: " + doubleValue + " -> " + doubleToInt);

        // 2. int na double
        double intToDouble = (double) intValue;
        System.out.println("2. int -> double: " + intValue + " -> " + intToDouble);

        // 3. char na int (kod ASCII)
        int charToInt = (int) charValue;
        System.out.println("3. char -> int: '" + charValue + "' -> " + charToInt);

        // 4. boolean na String
        String boolToString = String.valueOf(boolValue);
        System.out.println("4. boolean -> String: " + boolValue + " -> \"" + boolToString + "\"");

        scanner.close();
    }
}
