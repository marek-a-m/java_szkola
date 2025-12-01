/**
 * Zadanie 7: Dwie metody zwracające boolean i wyświetlające informacje na ekran,
 * wykorzystane w instrukcji if z operatorami logicznymi
 */
public class Zad7_MetodyBoolean {

    static boolean czyParzysta(int liczba) {
        System.out.println("Sprawdzam czy " + liczba + " jest parzysta...");
        boolean wynik = (liczba % 2 == 0);
        System.out.println("Wynik: " + wynik);
        return wynik;
    }

    static boolean czyDodatnia(int liczba) {
        System.out.println("Sprawdzam czy " + liczba + " jest dodatnia...");
        boolean wynik = (liczba > 0);
        System.out.println("Wynik: " + wynik);
        return wynik;
    }

    public static void main(String[] args) {
        System.out.println("=== METODY BOOLEAN Z OPERATORAMI LOGICZNYMI ===\n");

        int n = 8;

        // Operator AND (&&)
        System.out.println("--- Operator && (AND) ---");
        System.out.println("Liczba: " + n);
        if (czyParzysta(n) && czyDodatnia(n)) {
            System.out.println("Liczba jest parzysta I dodatnia\n");
        }

        // Operator OR (||)
        n = -3;
        System.out.println("--- Operator || (OR) ---");
        System.out.println("Liczba: " + n);
        if (czyParzysta(n) || czyDodatnia(n)) {
            System.out.println("Liczba jest parzysta LUB dodatnia\n");
        } else {
            System.out.println("Liczba nie jest ani parzysta ani dodatnia\n");
        }

        // Operator NOT (!)
        n = 7;
        System.out.println("--- Operator ! (NOT) ---");
        System.out.println("Liczba: " + n);
        if (!czyParzysta(n)) {
            System.out.println("Liczba NIE jest parzysta");
        }
    }
}
