package java_szkola.lab3;

/**
 * Zadanie 8: Tablica typow prostych
 */
public class Zad8_TablicaTypowProstych {
    public static void main(String[] args) {
        System.out.println("=== TABLICE TYPOW PROSTYCH ===\n");

        // Tablica int
        System.out.println("--- Tablica int ---");
        int[] liczby = {10, 20, 30, 40, 50};
        System.out.println("Elementy:");
        for (int i = 0; i < liczby.length; i++) {
            System.out.println("liczby[" + i + "] = " + liczby[i]);
        }

        // Tablica double
        System.out.println("\n--- Tablica double ---");
        double[] ceny = new double[3];
        ceny[0] = 19.99;
        ceny[1] = 29.99;
        ceny[2] = 39.99;
        System.out.println("Elementy:");
        for (int i = 0; i < ceny.length; i++) {
            System.out.println("ceny[" + i + "] = " + ceny[i]);
        }

        // Tablica char
        System.out.println("\n--- Tablica char ---");
        char[] litery = {'J', 'A', 'V', 'A'};
        System.out.print("Elementy: ");
        for (char c : litery) {
            System.out.print(c + " ");
        }
        System.out.println();

        // Tablica boolean
        System.out.println("\n--- Tablica boolean ---");
        boolean[] flagi = {true, false, true, true};
        System.out.println("Elementy:");
        for (int i = 0; i < flagi.length; i++) {
            System.out.println("flagi[" + i + "] = " + flagi[i]);
        }

        // Modyfikacja elementow
        System.out.println("\n--- Modyfikacja elementow ---");
        System.out.println("Przed: liczby[0] = " + liczby[0]);
        liczby[0] = 100;
        System.out.println("Po: liczby[0] = " + liczby[0]);

        // Dlugosc tablicy
        System.out.println("\n--- Wlasciwosc length ---");
        System.out.println("liczby.length = " + liczby.length);
        System.out.println("ceny.length = " + ceny.length);
        System.out.println("litery.length = " + litery.length);
    }
}
