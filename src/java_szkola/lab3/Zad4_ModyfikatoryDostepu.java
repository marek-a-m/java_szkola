package java_szkola.lab3;

/**
 * Zadanie 4: Modyfikatory dostepnosci
 */
public class Zad4_ModyfikatoryDostepu {
    public static void main(String[] args) {

        DemoModyfikatory demo = new DemoModyfikatory();

        // Dostep do pol
        System.out.println("\nDostep z tej samej klasy/pakietu:");
        System.out.println("public: " + demo.publiczne);
        System.out.println("protected: " + demo.chronione);
        System.out.println("default: " + demo.domyslne);
        // demo.prywatne - BLAD! niedostepne

        // Dostep do metod
        System.out.println("\n--- Test metod ---");
        demo.metodaPubliczna();
        demo.metodaChroniona();
        demo.metodaDomyslna();
        // demo.metodaPrywatna() - BLAD!

        // Konstruktory
        System.out.println("\n--- Test konstruktorow ---");
        DemoModyfikatory d1 = new DemoModyfikatory();        // publiczny
        DemoModyfikatory d2 = new DemoModyfikatory("test");  // domyslny
    }
}

class DemoModyfikatory {
    // Pola z roznymi modyfikatorami
    public String publiczne = "publiczne";
    protected String chronione = "chronione";
    String domyslne = "domyslne (package-private)";
    private String prywatne = "prywatne";

    // Konstruktor publiczny
    public DemoModyfikatory() {
        System.out.println("Konstruktor publiczny");
    }

    // Konstruktor domyslny (package-private)
    DemoModyfikatory(String param) {
        System.out.println("Konstruktor domyslny z parametrem: " + param);
    }

    // Metody z roznymi modyfikatorami
    public void metodaPubliczna() {
        System.out.println("Metoda publiczna - dostepna wszedzie");
        metodaPrywatna(); // dostep z wnetrza klasy
    }

    protected void metodaChroniona() {
        System.out.println("Metoda chroniona - pakiet i podklasy");
    }

    void metodaDomyslna() {
        System.out.println("Metoda domyslna - tylko pakiet");
    }

    private void metodaPrywatna() {
        System.out.println("Metoda prywatna - tylko ta klasa");
    }

    // Getter dla pola prywatnego
    public String getPrywatne() {
        return prywatne;
    }
}
