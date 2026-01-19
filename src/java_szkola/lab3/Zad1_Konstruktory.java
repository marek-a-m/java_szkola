package java_szkola.lab3;

/**
 * Zadanie 1: Konstruktory z parametrami i bez
 */
public class Zad1_Konstruktory {
    public static void main(String[] args) {
        System.out.println("=== KONSTRUKTORY ===\n");


        System.out.println("--- Konstruktor bezparametrowy ---");
        Produkt p1 = new Produkt();
        p1.wyswietl();

        System.out.println("\n--- Konstruktor z parametrami ---");
        Produkt p2 = new Produkt("Laptop", 2500.0);
        p2.wyswietl();


        System.out.println("\n--- Konstruktor z jednym parametrem ---");
        Produkt p3 = new Produkt("Telefon");
        p3.wyswietl();

    }
}

class Produkt {
    private String nazwa;
    private double cena;

    // Konstruktor bezparametrowy
    public Produkt() {
        System.out.println("Wywolano konstruktor bezparametrowy");
        this.nazwa = "Nieznany";
        this.cena = 0.0;
    }

    // Konstruktor z jednym parametrem
    public Produkt(String nazwa) {
        System.out.println("Wywolano konstruktor z 1 parametrem");
        this.nazwa = nazwa;
        this.cena = 0.0;
    }

    // Konstruktor z dwoma parametrami
    public Produkt(String nazwa, double cena) {
        System.out.println("Wywolano konstruktor z 2 parametrami");
        this.nazwa = nazwa;
        this.cena = cena;
    }

    public void wyswietl() {
        System.out.println("Produkt: " + nazwa + ", cena: " + cena + " zl");
    }
}
