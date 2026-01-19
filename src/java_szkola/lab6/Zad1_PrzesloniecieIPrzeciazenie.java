package java_szkola.lab6;

class Bazowa {
    void metoda() {
        System.out.println("Metoda klasy bazowej");
    }

    void metoda(String tekst) {
        System.out.println("Metoda bazowa z parametrem: " + tekst);
    }
}

class Potomna extends Bazowa {
    @Override
    void metoda() {
        System.out.println("Przeslonieta metoda klasy potomnej");
    }

    void metoda(int liczba) {
        System.out.println("Przeciazona metoda w potomnej: " + liczba);
    }

    void metoda(String tekst, int liczba) {
        System.out.println("Przeciazona metoda: " + tekst + ", " + liczba);
    }
}

public class Zad1_PrzesloniecieIPrzeciazenie {
    public static void main(String[] args) {
        System.out.println("=== PRZESLONIECIE I PRZECIAZENIE ===\n");

        System.out.println("--- Klasa bazowa ---");
        Bazowa bazowa = new Bazowa();
        bazowa.metoda();
        bazowa.metoda("test");

        System.out.println("\n--- Klasa potomna ---");
        Potomna potomna = new Potomna();
        potomna.metoda();
        potomna.metoda("test");
        potomna.metoda(42);
        potomna.metoda("tekst", 100);

        System.out.println("\n--- Polimorfizm (referencja bazowa) ---");
        Bazowa polimorficzna = new Potomna();
        polimorficzna.metoda();
        polimorficzna.metoda("abc");
    }
}
