/**
 * Zadanie 8: Klasa z informacjami o owocu, konstruktor i metody
 */
public class Zad8_Owoc {
    String nazwa;
    String kolor;
    double cena;

    // Konstruktor
    public Zad8_Owoc(String nazwa, String kolor, double cena) {
        this.nazwa = nazwa;
        this.kolor = kolor;
        this.cena = cena;
    }

    // Metoda dodająca informacje
    public void dodajInformacje(String nazwa, String kolor, double cena) {
        this.nazwa = nazwa;
        this.kolor = kolor;
        this.cena = cena;
    }

    // Metoda wyświetlająca informacje
    public void wyswietlInformacje() {
        System.out.println("Nazwa: " + nazwa);
        System.out.println("Kolor: " + kolor);
        System.out.println("Cena: " + cena + " zł/kg");
    }

    public static void main(String[] args) {
        System.out.println("=== KLASA OWOC ===\n");

        // Tworzenie owocu konstruktorem
        Zad8_Owoc owoc1 = new Zad8_Owoc("Jabłko", "Czerwony", 4.50);
        owoc1.wyswietlInformacje();

        System.out.println();

        // Tworzenie i modyfikacja
        Zad8_Owoc owoc2 = new Zad8_Owoc("", "", 0);
        owoc2.dodajInformacje("Banan", "Żółty", 6.99);
        owoc2.wyswietlInformacje();
    }
}
