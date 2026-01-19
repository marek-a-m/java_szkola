package java_szkola.lab3;

/**
 * Zadanie 12: Informacja o pakietach
 * Klasy MyCharacter i TestCharacter znajduja sie w:
 * - src/myapp/MyCharacter.java
 * - src/myapp/testowanie/TestCharacter.java
 *
 * Uruchomienie: java -cp out myapp.testowanie.TestCharacter
 */
public class Zad12_Pakiety {
    public static void main(String[] args) {
        System.out.println("=== PAKIETY W JAVIE ===\n");

        System.out.println("Zadanie 12 wymaga utworzenia struktury pakietow:");
        System.out.println();
        System.out.println("src/");
        System.out.println("  myapp/");
        System.out.println("    MyCharacter.java       <- klasa postaci");
        System.out.println("    testowanie/");
        System.out.println("      TestCharacter.java   <- klasa testowa");
        System.out.println();
        System.out.println("Kompilacja:");
        System.out.println("  javac -d out src/myapp/MyCharacter.java");
        System.out.println("  javac -d out -cp out src/myapp/testowanie/TestCharacter.java");
        System.out.println();
        System.out.println("Uruchomienie:");
        System.out.println("  java -cp out myapp.testowanie.TestCharacter");
        System.out.println();
        System.out.println("--- Struktura pakietow ---");
        System.out.println("package myapp;              // deklaracja pakietu");
        System.out.println("import myapp.MyCharacter;   // import klasy z pakietu");
    }
}
