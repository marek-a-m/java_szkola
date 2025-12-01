import java.util.Scanner;

/**
 * Zadanie 2: Program konwertujący łańcuch znaków na liczby odpowiednich typów
 * Użytkownik może wybrać typ: int, long, float, double
 */
public class Zad2_Konwersja {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KONWERSJA STRING NA TYPY LICZBOWE ===\n");

        System.out.print("Podaj łańcuch znaków do konwersji: ");
        String input = scanner.nextLine();

        System.out.println("\nWybierz typ docelowy:");
        System.out.println("1. int");
        System.out.println("2. long");
        System.out.println("3. float");
        System.out.println("4. double");
        System.out.print("Twój wybór (1-4): ");

        int wybor = scanner.nextInt();

        System.out.println("\n--- Wynik konwersji ---");

        try {
            switch (wybor) {
                case 1:
                    int intValue = Integer.parseInt(input);
                    System.out.println("String \"" + input + "\" -> int: " + intValue);
                    System.out.println("Typ: " + ((Object) intValue).getClass().getSimpleName());
                    break;
                case 2:
                    long longValue = Long.parseLong(input);
                    System.out.println("String \"" + input + "\" -> long: " + longValue);
                    System.out.println("Typ: " + ((Object) longValue).getClass().getSimpleName());
                    break;
                case 3:
                    float floatValue = Float.parseFloat(input);
                    System.out.println("String \"" + input + "\" -> float: " + floatValue);
                    System.out.println("Typ: " + ((Object) floatValue).getClass().getSimpleName());
                    break;
                case 4:
                    double doubleValue = Double.parseDouble(input);
                    System.out.println("String \"" + input + "\" -> double: " + doubleValue);
                    System.out.println("Typ: " + ((Object) doubleValue).getClass().getSimpleName());
                    break;
                default:
                    System.out.println("Nieprawidłowy wybór!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Błąd konwersji! Podany string nie może być przekonwertowany na wybrany typ.");
            System.out.println("Szczegóły: " + e.getMessage());
        }

        scanner.close();
    }
}
