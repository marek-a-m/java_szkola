package java_szkola.lab3;

/**
 * Zadanie 9: Tablica obiektow
 */
public class Zad9_TablicaObiektow {
    public static void main(String[] args) {
        System.out.println("=== TABLICA OBIEKTOW ===\n");

        // Tworzenie tablicy obiektow
        System.out.println("--- Tworzenie tablicy Pracownik[] ---");
        Pracownik[] pracownicy = new Pracownik[3];

        // Inicjalizacja obiektow
        pracownicy[0] = new Pracownik("Jan Kowalski", "Programista", 5000);
        pracownicy[1] = new Pracownik("Anna Nowak", "Tester", 4500);
        pracownicy[2] = new Pracownik("Piotr Wisniewski", "Manager", 7000);

        // Odwolanie do elementow
        System.out.println("\n--- Odwolanie do elementow ---");
        for (int i = 0; i < pracownicy.length; i++) {
            System.out.println("pracownicy[" + i + "]:");
            pracownicy[i].wyswietl();
            System.out.println();
        }

        // Dostep do pol przez tablice
        System.out.println("--- Dostep do pol ---");
        System.out.println("pracownicy[0].getImie() = " + pracownicy[0].getImie());
        System.out.println("pracownicy[1].getStanowisko() = " + pracownicy[1].getStanowisko());
        System.out.println("pracownicy[2].getPensja() = " + pracownicy[2].getPensja());

        // Iteracja for-each
        System.out.println("\n--- Iteracja for-each ---");
        for (Pracownik p : pracownicy) {
            System.out.println(p.getImie() + " - " + p.getStanowisko());
        }

        // Inicjalizacja przy deklaracji
        System.out.println("\n--- Inicjalizacja przy deklaracji ---");
        Pracownik[] zespol = {
            new Pracownik("Adam", "Junior", 3500),
            new Pracownik("Ewa", "Senior", 6000)
        };

        for (Pracownik p : zespol) {
            p.wyswietl();
            System.out.println();
        }
    }
}

class Pracownik {
    private String imie;
    private String stanowisko;
    private double pensja;

    public Pracownik(String imie, String stanowisko, double pensja) {
        this.imie = imie;
        this.stanowisko = stanowisko;
        this.pensja = pensja;
    }

    public String getImie() { return imie; }
    public String getStanowisko() { return stanowisko; }
    public double getPensja() { return pensja; }

    public void wyswietl() {
        System.out.println("Imie: " + imie);
        System.out.println("Stanowisko: " + stanowisko);
        System.out.println("Pensja: " + pensja + " zl");
    }
}
