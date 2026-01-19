package java_szkola.lab3;

/**
 * Zadanie 2: Kiedy uruchamiany jest Garbage Collector
 */
public class Zad2_GarbageCollector {
    public static void main(String[] args) {
        System.out.println("=== GARBAGE COLLECTOR - KIEDY DZIALA ===\n");

        System.out.println("GC uruchamiany jest automatycznie gdy:");
        System.out.println("1. Brakuje pamieci na stercie (heap)");
        System.out.println("2. JVM uzna to za odpowiedni moment");
        System.out.println("3. Zostanie wywolany System.gc() (tylko sugestia)\n");

        // Tworzenie obiektow
        System.out.println("--- Tworzenie obiektow ---");
        for (int i = 0; i < 5; i++) {
            ObiektGC obj = new ObiektGC("Obiekt_" + i);
            System.out.println("Utworzono: " + obj.getNazwa());
        }

        // Obiekty wychodza z zasiegu - kwalifikuja sie do GC
        System.out.println("\n--- Obiekty wyszly z zasiegu ---");
        System.out.println("Obiekty kwalifikuja sie do usuniecia przez GC");

        // Tworzenie duzej ilosci obiektow
        System.out.println("\n--- Tworzenie wielu obiektow ---");
        for (int i = 0; i < 100000; i++) {
            String s = new String("Tymczasowy_" + i);
        }
        System.out.println("Utworzono 100000 obiektow String");
        System.out.println("GC moze sie uruchomic automatycznie...");

        System.out.println("\n--- Koniec programu ---");
        System.out.println("GC uruchomi sie przy zamykaniu JVM");
    }
}

class ObiektGC {
    private String nazwa;

    public ObiektGC(String nazwa) {
        this.nazwa = nazwa;
    }

    public String getNazwa() {
        return nazwa;
    }

    @Override
    protected void finalize() {
        System.out.println("GC usuwa: " + nazwa);
    }
}
