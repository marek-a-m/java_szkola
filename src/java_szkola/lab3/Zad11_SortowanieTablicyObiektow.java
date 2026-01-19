package java_szkola.lab3;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Zadanie 11: Sortowanie tablicy obiektow
 */
public class Zad11_SortowanieTablicyObiektow {
    public static void main(String[] args) {
        System.out.println("=== SORTOWANIE TABLICY OBIEKTOW ===\n");

        // Tworzenie tablicy
        Gra[] gry = {
            new Gra("Wiedźmin 3", 2015, 9.5),
            new Gra("Cyberpunk 2077", 2020, 7.0),
            new Gra("GTA V", 2013, 9.0),
            new Gra("Minecraft", 2011, 9.2),
            new Gra("Fortnite", 2017, 7.5)
        };

        System.out.println("--- Lista przed sortowaniem ---");
        wyswietlGry(gry);

        // Sortowanie po roku (Bubble Sort)
        System.out.println("\n--- Sortowanie po roku (rosnaco) ---");
        Gra[] posortowaneRok = kopiuj(gry);
        sortujPoRoku(posortowaneRok);
        wyswietlGry(posortowaneRok);

        // Sortowanie po ocenie (malejaco)
        System.out.println("\n--- Sortowanie po ocenie (malejaco) ---");
        Gra[] posortowaneOcena = kopiuj(gry);
        sortujPoOcenieMalejaco(posortowaneOcena);
        wyswietlGry(posortowaneOcena);

        // Sortowanie po nazwie (alfabetycznie)
        System.out.println("\n--- Sortowanie po nazwie (alfabetycznie) ---");
        Gra[] posortowaneNazwa = kopiuj(gry);
        sortujPoNazwie(posortowaneNazwa);
        wyswietlGry(posortowaneNazwa);

        // Sortowanie z uzyciem Comparator
        System.out.println("\n--- Sortowanie z Comparator ---");
        Gra[] gry2 = kopiuj(gry);
        Arrays.sort(gry2, Comparator.comparingDouble(Gra::getOcena).reversed());
        System.out.println("Po ocenie (malejaco) z Comparator:");
        wyswietlGry(gry2);
    }

    // Sortowanie po roku (Bubble Sort)
    static void sortujPoRoku(Gra[] tablica) {
        int n = tablica.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (tablica[j].getRok() > tablica[j + 1].getRok()) {
                    Gra temp = tablica[j];
                    tablica[j] = tablica[j + 1];
                    tablica[j + 1] = temp;
                }
            }
        }
    }

    // Sortowanie po ocenie malejaco
    static void sortujPoOcenieMalejaco(Gra[] tablica) {
        int n = tablica.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (tablica[j].getOcena() < tablica[j + 1].getOcena()) {
                    Gra temp = tablica[j];
                    tablica[j] = tablica[j + 1];
                    tablica[j + 1] = temp;
                }
            }
        }
    }

    // Sortowanie po nazwie
    static void sortujPoNazwie(Gra[] tablica) {
        int n = tablica.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (tablica[j].getNazwa().compareTo(tablica[j + 1].getNazwa()) > 0) {
                    Gra temp = tablica[j];
                    tablica[j] = tablica[j + 1];
                    tablica[j + 1] = temp;
                }
            }
        }
    }

    static Gra[] kopiuj(Gra[] tablica) {
        Gra[] kopia = new Gra[tablica.length];
        for (int i = 0; i < tablica.length; i++) {
            kopia[i] = tablica[i];
        }
        return kopia;
    }

    static void wyswietlGry(Gra[] tablica) {
        for (Gra g : tablica) {
            System.out.printf("%-20s | %d | %.1f%n", g.getNazwa(), g.getRok(), g.getOcena());
        }
    }
}

class Gra {
    private String nazwa;
    private int rok;
    private double ocena;

    public Gra(String nazwa, int rok, double ocena) {
        this.nazwa = nazwa;
        this.rok = rok;
        this.ocena = ocena;
    }

    public String getNazwa() { return nazwa; }
    public int getRok() { return rok; }
    public double getOcena() { return ocena; }
}
