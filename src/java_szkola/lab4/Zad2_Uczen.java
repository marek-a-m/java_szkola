package java_szkola.lab4;

import java.util.ArrayList;


public class Zad2_Uczen {
    public static void main(String[] args) {
        System.out.println("=== KLASA UCZEN ===\n");

        // Tworzenie ucznia
        Uczen uczen1 = new Uczen("Piotr", "Wisniewski", "3A");

        // Dodawanie ocen
        System.out.println("--- Dodawanie ocen ---");
        uczen1.dodajOcene(5);
        uczen1.dodajOcene(4);
        uczen1.dodajOcene(5);
        uczen1.dodajOcene(3);
        uczen1.dodajOcene(4);

        // Proba dodania blednej oceny
        System.out.println("\n--- Proba dodania blednej oceny ---");
        uczen1.dodajOcene(7);
        uczen1.dodajOcene(0);

        // Wyswietlenie informacji
        System.out.println("\n--- Informacje o uczniu ---");
        uczen1.wyswietlInformacje();

        // Srednia
        System.out.println("\n--- Srednia ocen ---");
        System.out.println("Srednia: " + uczen1.obliczSrednia());

        // Drugi uczen
        System.out.println("\n--- Drugi uczen ---");
        Uczen uczen2 = new Uczen("Maria", "Zielinska", "2B");
        uczen2.dodajOcene(5);
        uczen2.dodajOcene(5);
        uczen2.dodajOcene(4);
        uczen2.wyswietlInformacje();
        System.out.println("Srednia: " + uczen2.obliczSrednia());
    }
}

class Uczen {
    // Prywatne pola
    private String imie;
    private String nazwisko;
    private String klasa;
    private ArrayList<Integer> oceny;

    // Konstruktor
    public Uczen(String imie, String nazwisko, String klasa) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.klasa = klasa;
        this.oceny = new ArrayList<>();
    }

    // Gettery
    public String getImie() {
        return imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public String getKlasa() {
        return klasa;
    }

    public ArrayList<Integer> getOceny() {
        return new ArrayList<>(oceny); // zwraca kopie
    }

    // Settery
    public void setImie(String imie) {
        this.imie = imie;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public void setKlasa(String klasa) {
        this.klasa = klasa;
    }

    // Metoda dodajaca ocene z walidacja
    public void dodajOcene(int ocena) {
        if (ocena >= 1 && ocena <= 6) {
            oceny.add(ocena);
            System.out.println("Dodano ocene: " + ocena);
        } else {
            System.out.println("Blad: ocena musi byc w zakresie 1-6");
        }
    }

    // Metoda obliczajaca srednia
    public double obliczSrednia() {
        if (oceny.isEmpty()) {
            return 0.0;
        }
        int suma = 0;
        for (int ocena : oceny) {
            suma += ocena;
        }
        return (double) suma / oceny.size();
    }

    // Metoda wyswietlajaca informacje
    public void wyswietlInformacje() {
        System.out.println("Uczen: " + imie + " " + nazwisko);
        System.out.println("Klasa: " + klasa);
        System.out.print("Oceny: ");
        for (int ocena : oceny) {
            System.out.print(ocena + " ");
        }
        System.out.println();
    }
}
