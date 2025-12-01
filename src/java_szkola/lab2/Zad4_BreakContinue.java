/**
 * Zadanie 4: Testowanie działania słów kluczowych break i continue wraz z etykietą
 */
public class Zad4_BreakContinue {
    public static void main(String[] args) {
        System.out.println("=== BREAK I CONTINUE Z ETYKIETAMI ===\n");

        // Przykład 1: Zwykły break
        System.out.println("--- Przykład 1: Zwykły break ---");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Break przy i = " + i);
                break;
            }
            System.out.println("i = " + i);
        }

        // Przykład 2: Zwykły continue
        System.out.println("\n--- Przykład 2: Zwykły continue ---");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("Continue przy i = " + i + " (pomijam)");
                continue;
            }
            System.out.println("i = " + i);
        }

        // Przykład 3: Break z etykietą - wychodzi z zewnętrznej pętli
        System.out.println("\n--- Przykład 3: Break z etykietą ---");
        zewnetrzna:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.println("i=" + i + ", j=" + j);
                if (i == 2 && j == 2) {
                    System.out.println("Break zewnetrzna przy i=2, j=2");
                    break zewnetrzna;
                }
            }
        }
        System.out.println("Po pętli zewnętrznej");

        // Przykład 4: Continue z etykietą - przechodzi do następnej iteracji zewnętrznej pętli
        System.out.println("\n--- Przykład 4: Continue z etykietą ---");
        petlaGlowna:
        for (int i = 1; i <= 3; i++) {
            System.out.println("Zewnętrzna pętla: i = " + i);
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    System.out.println("  Continue petlaGlowna przy j=2");
                    continue petlaGlowna;
                }
                System.out.println("  Wewnętrzna pętla: j = " + j);
            }
        }

        // Przykład 5: Praktyczne zastosowanie - szukanie elementu w tablicy 2D
        System.out.println("\n--- Przykład 5: Szukanie elementu w tablicy 2D ---");
        int[][] tablica = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int szukana = 5;
        boolean znaleziono = false;

        szukaj:
        for (int i = 0; i < tablica.length; i++) {
            for (int j = 0; j < tablica[i].length; j++) {
                System.out.println("Sprawdzam [" + i + "][" + j + "] = " + tablica[i][j]);
                if (tablica[i][j] == szukana) {
                    System.out.println("Znaleziono " + szukana + " na pozycji [" + i + "][" + j + "]");
                    znaleziono = true;
                    break szukaj;
                }
            }
        }

        if (!znaleziono) {
            System.out.println("Nie znaleziono elementu " + szukana);
        }

        // Przykład 6: Break bez etykiety w zagnieżdżonych pętlach (dla porównania)
        System.out.println("\n--- Przykład 6: Break BEZ etykiety (dla porównania) ---");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.println("i=" + i + ", j=" + j);
                if (j == 2) {
                    System.out.println("Break wewnętrznej pętli przy j=2");
                    break; // wychodzi tylko z wewnętrznej pętli
                }
            }
            System.out.println("Kontynuacja zewnętrznej pętli");
        }
    }
}
