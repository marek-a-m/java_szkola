package java_szkola.lab3;

/**
 * Zadanie 7: Test metod klasy Object w wlasnej klasie
 */
public class Zad7_TestObjectMetody {
    public static void main(String[] args) throws CloneNotSupportedException {
        System.out.println("=== TEST METOD OBJECT ===\n");

        // Tworzenie obiektow
        Ksiazka k1 = new Ksiazka("Wiedzmin", "Sapkowski", 1990);
        Ksiazka k2 = new Ksiazka("Wiedzmin", "Sapkowski", 1990);
        Ksiazka k3 = new Ksiazka("Hobbit", "Tolkien", 1937);

        // Test toString()
        System.out.println("--- toString() ---");
        System.out.println("k1.toString(): " + k1.toString());
        System.out.println("k3.toString(): " + k3.toString());

        // Test equals()
        System.out.println("\n--- equals() ---");
        System.out.println("k1.equals(k2): " + k1.equals(k2) + " (ta sama zawartosc)");
        System.out.println("k1.equals(k3): " + k1.equals(k3) + " (rozna zawartosc)");
        System.out.println("k1 == k2: " + (k1 == k2) + " (rozne obiekty)");

        // Test hashCode()
        System.out.println("\n--- hashCode() ---");
        System.out.println("k1.hashCode(): " + k1.hashCode());
        System.out.println("k2.hashCode(): " + k2.hashCode());
        System.out.println("k3.hashCode(): " + k3.hashCode());
        System.out.println("k1 i k2 maja ten sam hash: " + (k1.hashCode() == k2.hashCode()));

        // Test clone()
        System.out.println("\n--- clone() ---");
        Ksiazka k4 = k1.clone();
        System.out.println("k4 = k1.clone()");
        System.out.println("k4.toString(): " + k4.toString());
        System.out.println("k1.equals(k4): " + k1.equals(k4));
        System.out.println("k1 == k4: " + (k1 == k4) + " (rozne obiekty)");

        // Test getClass()
        System.out.println("\n--- getClass() ---");
        System.out.println("k1.getClass(): " + k1.getClass());
        System.out.println("k1.getClass().getName(): " + k1.getClass().getName());
        System.out.println("k1.getClass().getSimpleName(): " + k1.getClass().getSimpleName());
    }
}

class Ksiazka implements Cloneable {
    private String tytul;
    private String autor;
    private int rokWydania;

    public Ksiazka(String tytul, String autor, int rokWydania) {
        this.tytul = tytul;
        this.autor = autor;
        this.rokWydania = rokWydania;
    }

    // Nadpisanie toString()
    @Override
    public String toString() {
        return "Ksiazka{tytul='" + tytul + "', autor='" + autor + "', rok=" + rokWydania + "}";
    }

    // Nadpisanie equals()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Ksiazka ksiazka = (Ksiazka) obj;
        return rokWydania == ksiazka.rokWydania &&
               tytul.equals(ksiazka.tytul) &&
               autor.equals(ksiazka.autor);
    }

    // Nadpisanie hashCode()
    @Override
    public int hashCode() {
        int result = tytul.hashCode();
        result = 31 * result + autor.hashCode();
        result = 31 * result + rokWydania;
        return result;
    }

    // Nadpisanie clone()
    @Override
    public Ksiazka clone() throws CloneNotSupportedException {
        return (Ksiazka) super.clone();
    }
}
