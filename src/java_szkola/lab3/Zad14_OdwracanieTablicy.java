package java_szkola.lab3;

/**
 * Zadanie 14: Odwracanie kolejnosci tablicy
 */
public class Zad14_OdwracanieTablicy {
    public static void main(String[] args) {
        System.out.println("=== ODWRACANIE TABLICY ===\n");

        // Tablica testowa
        int[] liczby = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("--- Tablica przed odwroceniem ---");
        wyswietlTablice(liczby);

        // Odwracanie
        odwrocTablice(liczby);

        System.out.println("\n--- Tablica po odwroceniu ---");
        wyswietlTablice(liczby);

        // Test z tablica nieparzystej dlugosci
        System.out.println("\n--- Test z tablica nieparzystej dlugosci ---");
        int[] liczby2 = {10, 20, 30, 40, 50};
        System.out.println("Przed: ");
        wyswietlTablice(liczby2);
        odwrocTablice(liczby2);
        System.out.println("Po: ");
        wyswietlTablice(liczby2);

        // Odwracanie z nowa tablica (bez modyfikacji oryginalnej)
        System.out.println("\n--- Odwracanie do nowej tablicy ---");
        int[] oryginalna = {5, 10, 15, 20};
        int[] odwrocona = odwrocDoNowej(oryginalna);
        System.out.println("Oryginalna: ");
        wyswietlTablice(oryginalna);
        System.out.println("Odwrocona (nowa): ");
        wyswietlTablice(odwrocona);
    }

    /**
     * Odwraca kolejnosc elementow w tablicy (modyfikuje oryginal)
     */
    static void odwrocTablice(int[] tablica) {
        int n = tablica.length;
        for (int i = 0; i < n / 2; i++) {
            // Zamiana elementow: i <-> (n-1-i)
            int temp = tablica[i];
            tablica[i] = tablica[n - 1 - i];
            tablica[n - 1 - i] = temp;
        }
    }

    /**
     * Tworzy nowa tablice z odwrocona kolejnoscia
     */
    static int[] odwrocDoNowej(int[] tablica) {
        int n = tablica.length;
        int[] wynik = new int[n];
        for (int i = 0; i < n; i++) {
            wynik[i] = tablica[n - 1 - i];
        }
        return wynik;
    }

    static void wyswietlTablice(int[] tablica) {
        System.out.print("[ ");
        for (int i = 0; i < tablica.length; i++) {
            System.out.print(tablica[i]);
            if (i < tablica.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }
}
