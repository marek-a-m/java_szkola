package java_szkola.lab3;

/**
 * Zadanie 10: Wyszukiwanie elementu w tablicy obiektow
 */
public class Zad10_WyszukiwanieWTablicy {
    public static void main(String[] args) {
        System.out.println("=== WYSZUKIWANIE W TABLICY OBIEKTOW ===\n");

        // Tworzenie tablicy
        Film[] filmy = {
            new Film("Incepcja", "Nolan", 2010),
            new Film("Matrix", "Wachowski", 1999),
            new Film("Interstellar", "Nolan", 2014),
            new Film("Gladiator", "Scott", 2000),
            new Film("Joker", "Phillips", 2019)
        };

        System.out.println("--- Lista filmow ---");
        for (Film f : filmy) {
            System.out.println(f);
        }

        // Wyszukiwanie po tytule
        System.out.println("\n--- Wyszukiwanie po tytule ---");
        String szukanyTytul = "Matrix";
        Film znaleziony = znajdzPoTytule(filmy, szukanyTytul);
        if (znaleziony != null) {
            System.out.println("Znaleziono: " + znaleziony);
        } else {
            System.out.println("Nie znaleziono filmu: " + szukanyTytul);
        }

        // Wyszukiwanie po rezyserze
        System.out.println("\n--- Wyszukiwanie po rezyserze ---");
        String szukanyRezyser = "Nolan";
        System.out.println("Filmy rezysera " + szukanyRezyser + ":");
        Film[] filmyRezysera = znajdzPoRezyserze(filmy, szukanyRezyser);
        for (Film f : filmyRezysera) {
            if (f != null) {
                System.out.println("  " + f);
            }
        }

        // Wyszukiwanie po roku
        System.out.println("\n--- Wyszukiwanie po roku ---");
        int szukanyRok = 2010;
        int indeks = znajdzIndeksPoRoku(filmy, szukanyRok);
        if (indeks >= 0) {
            System.out.println("Film z roku " + szukanyRok + " na indeksie " + indeks + ": " + filmy[indeks]);
        }

        // Wyszukiwanie - czy istnieje
        System.out.println("\n--- Sprawdzanie czy istnieje ---");
        System.out.println("Czy istnieje 'Avatar': " + czyIstnieje(filmy, "Avatar"));
        System.out.println("Czy istnieje 'Joker': " + czyIstnieje(filmy, "Joker"));
    }

    // Wyszukiwanie po tytule
    static Film znajdzPoTytule(Film[] tablica, String tytul) {
        for (Film f : tablica) {
            if (f.getTytul().equals(tytul)) {
                return f;
            }
        }
        return null;
    }

    // Wyszukiwanie wszystkich filmow rezysera
    static Film[] znajdzPoRezyserze(Film[] tablica, String rezyser) {
        Film[] wynik = new Film[tablica.length];
        int count = 0;
        for (Film f : tablica) {
            if (f.getRezyser().equals(rezyser)) {
                wynik[count++] = f;
            }
        }
        return wynik;
    }

    // Wyszukiwanie indeksu po roku
    static int znajdzIndeksPoRoku(Film[] tablica, int rok) {
        for (int i = 0; i < tablica.length; i++) {
            if (tablica[i].getRok() == rok) {
                return i;
            }
        }
        return -1;
    }

    // Sprawdzanie czy istnieje
    static boolean czyIstnieje(Film[] tablica, String tytul) {
        return znajdzPoTytule(tablica, tytul) != null;
    }
}

class Film {
    private String tytul;
    private String rezyser;
    private int rok;

    public Film(String tytul, String rezyser, int rok) {
        this.tytul = tytul;
        this.rezyser = rezyser;
        this.rok = rok;
    }

    public String getTytul() { return tytul; }
    public String getRezyser() { return rezyser; }
    public int getRok() { return rok; }

    @Override
    public String toString() {
        return tytul + " (" + rok + ") - rez. " + rezyser;
    }
}
