package java_szkola.lab3;

/**
 * Zadanie 3: Reczne uruchomienie Garbage Collectora
 */
public class Zad3_GCManualny {
    public static void main(String[] args) {
        System.out.println("=== RECZNE URUCHOMIENIE GC ===\n");

        // Tworzenie obiektow
        System.out.println("--- Tworzenie obiektow ---");
        ObiektDoUsuniecia obj1 = new ObiektDoUsuniecia("Pierwszy");
        ObiektDoUsuniecia obj2 = new ObiektDoUsuniecia("Drugi");
        ObiektDoUsuniecia obj3 = new ObiektDoUsuniecia("Trzeci");

        // Sprawdzenie pamieci przed
        Runtime runtime = Runtime.getRuntime();
        System.out.println("\n--- Pamiec przed GC ---");
        System.out.println("Pamiec calkowita: " + runtime.totalMemory() / 1024 + " KB");
        System.out.println("Pamiec wolna: " + runtime.freeMemory() / 1024 + " KB");
        System.out.println("Pamiec uzywana: " + (runtime.totalMemory() - runtime.freeMemory()) / 1024 + " KB");

        // Usuwanie referencji
        System.out.println("\n--- Usuwanie referencji ---");
        obj1 = null;
        obj2 = null;
        obj3 = null;
        System.out.println("Referencje ustawione na null");

        // Reczne wywolanie GC

        System.gc();

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {}

        System.out.println("\n--- Pamiec po GC ---");
        System.out.println("Pamiec calkowita: " + runtime.totalMemory() / 1024 + " KB");
        System.out.println("Pamiec wolna: " + runtime.freeMemory() / 1024 + " KB");
        System.out.println("Pamiec uzywana: " + (runtime.totalMemory() - runtime.freeMemory()) / 1024 + " KB");

        System.out.println("\n--- Wnioski ---");
        System.out.println("System.gc() nie gwarantuje natychmiastowego usuniecia");
        System.out.println("JVM sam decyduje kiedy uruchomic GC");
    }
}

class ObiektDoUsuniecia {
    private String nazwa;
    private byte[] dane = new byte[1024]; // 1KB danych

    public ObiektDoUsuniecia(String nazwa) {
        this.nazwa = nazwa;
        System.out.println("Utworzono obiekt: " + nazwa);
    }

    @Override
    protected void finalize() {
        System.out.println("Finalize wywolane dla: " + nazwa);
    }
}
