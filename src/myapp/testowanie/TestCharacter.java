package myapp.testowanie;

import myapp.MyCharacter;

/**
 * Zadanie 12: Klasa testowa w pakiecie myapp.testowanie
 */
public class TestCharacter {
    public static void main(String[] args) {
        System.out.println("=== TEST KLASY MyCharacter ===\n");

        // Tworzenie obiektu przez konstruktor
        System.out.println("--- Tworzenie postaci przez konstruktor ---");
        MyCharacter postac1 = new MyCharacter("Geralt", "Wiedzmin", "Czlowiek", 85);
        postac1.wyswietlInformacje();

        // Tworzenie i ustawianie przez settery
        System.out.println("\n--- Tworzenie i ustawianie przez settery ---");
        MyCharacter postac2 = new MyCharacter("", "", "", 0);
        postac2.setImie("Legolas");
        postac2.setKlasaPostaci("Lucznik");
        postac2.setRasa("Elf");
        postac2.setSila(70);
        postac2.wyswietlInformacje();

        // Uzycie getterow
        System.out.println("\n--- Uzycie getterow ---");
        System.out.println("Imie postac1: " + postac1.getImie());
        System.out.println("Klasa postac2: " + postac2.getKlasaPostaci());
        System.out.println("Rasa postac2: " + postac2.getRasa());
        System.out.println("Sila postac1: " + postac1.getSila());

        // Tablica postaci
        System.out.println("\n--- Tablica postaci ---");
        MyCharacter[] druzyna = {
            new MyCharacter("Gandalf", "Mag", "Maiar", 95),
            new MyCharacter("Aragorn", "Wojownik", "Czlowiek", 80),
            new MyCharacter("Gimli", "Wojownik", "Krasnolud", 75)
        };

        for (MyCharacter p : druzyna) {
            System.out.println(p.toString());
        }
    }
}
