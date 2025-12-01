/**
 * Zadanie 3: Testowanie działania operatora trójargumentowego (warunkowego)
 * Składnia: warunek ? wartość_jeśli_prawda : wartość_jeśli_fałsz
 */
public class Zad3_OperatorTrojargumentowy {
    public static void main(String[] args) {
        System.out.println("=== OPERATOR TRÓJARGUMENTOWY (TERNARY) ===\n");

        // Przykład 1: Sprawdzanie parzystości
        int liczba = 7;
        String wynik = (liczba % 2 == 0) ? "parzysta" : "nieparzysta";
        System.out.println("Liczba " + liczba + " jest " + wynik);

        // Przykład 2: Znajdowanie większej liczby
        int a = 15, b = 23;
        int wieksza = (a > b) ? a : b;
        System.out.println("Max(" + a + ", " + b + ") = " + wieksza);
    }
}
