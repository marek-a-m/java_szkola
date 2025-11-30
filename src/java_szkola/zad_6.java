/**
 * Zadanie 6: Prosta klasa dla obiektu z dziedziny - Gitara
 *
 * Opis klasy:
 * Klasa reprezentuje gitare - instrument muzyczny.
 *
 * Pola (5 cech):
 * - marka: producent gitary (np. Fender, Gibson)
 * - model: nazwa modelu gitary
 * - liczbaStrun: ilosc strun (6, 7, 12)
 * - czyElektryczna: czy gitara jest elektryczna
 * - cena: cena gitary w PLN
 *
 * Metody wykorzystujace pola:
 * - wyswietlInfo() - wyswietla wszystkie informacje o gitarze
 * - czyDroga() - sprawdza czy cena > 5000 PLN
 * - opisTypu() - zwraca opis typu gitary na podstawie pol
 */
public class zad_6 {
    // Pola klasy
    String marka;
    String model;
    int liczbaStrun;
    boolean czyElektryczna;
    double cena;

    // Metoda wyswietlajaca informacje
    void wyswietlInfo() {
        System.out.println("Marka: " + marka);
        System.out.println("Model: " + model);
        System.out.println("Liczba strun: " + liczbaStrun);
        System.out.println("Elektryczna: " + czyElektryczna);
        System.out.println("Cena: " + cena + " PLN");
    }

    // Metoda sprawdzajaca czy gitara jest droga
    boolean czyDroga() {
        return cena > 5000;
    }

    // Metoda zwracajaca opis typu
    String opisTypu() {
        String typ = czyElektryczna ? "elektryczna" : "akustyczna";
        return typ + " gitara " + liczbaStrun + "-strunowa";
    }

    public static void main(String[] args) {
        zad_6 gitara = new zad_6();
        gitara.marka = "Fender";
        gitara.model = "Stratocaster";
        gitara.liczbaStrun = 6;
        gitara.czyElektryczna = true;
        gitara.cena = 7500.0;

        System.out.println("=== Informacje o gitarze ===");
        gitara.wyswietlInfo();
        System.out.println("\nTyp: " + gitara.opisTypu());
        System.out.println("Czy droga: " + gitara.czyDroga());
    }
}
