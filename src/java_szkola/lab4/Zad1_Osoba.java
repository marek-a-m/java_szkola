package java_szkola.lab4;

import java.util.Scanner;


public class Zad1_Osoba {
    public static void main(String[] args) {
        System.out.println("=== KLASA OSOBA ===\n");

        // Tworzenie obiektu z konstruktorem
        System.out.println("--- Tworzenie przez konstruktor ---");
        Osoba osoba1 = new Osoba("Jan", "Kowalski", 25);
        osoba1.wyswietl();

        // Tworzenie pustego obiektu i ustawianie pol
        System.out.println("\n--- Ustawianie przez settery ---");
        Osoba osoba2 = new Osoba();
        osoba2.setImie("Anna");
        osoba2.setNazwisko("Nowak");
        osoba2.setWiek(30);
        osoba2.wyswietl();

        // Uzycie getterow
        System.out.println("\n--- Uzycie getterow ---");
        System.out.println("Imie: " + osoba1.getImie());
        System.out.println("Nazwisko: " + osoba1.getNazwisko());
        System.out.println("Wiek: " + osoba1.getWiek());

        // Wprowadzanie danych przez uzytkownika
        System.out.println("\n--- Wprowadzanie danych ---");
        Osoba osoba3 = new Osoba();
        osoba3.wprowadzDane();
        System.out.println("\nWprowadzone dane:");
        osoba3.wyswietl();
    }
}

class Osoba {
    // Prywatne pola
    private String imie;
    private String nazwisko;
    private int wiek;

    // Konstruktor domyslny
    public Osoba() {
        this.imie = "";
        this.nazwisko = "";
        this.wiek = 0;
    }

    // Konstruktor z parametrami
    public Osoba(String imie, String nazwisko, int wiek) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.wiek = wiek;
    }

    // Gettery
    public String getImie() {
        return imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public int getWiek() {
        return wiek;
    }

    // Settery
    public void setImie(String imie) {
        this.imie = imie;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public void setWiek(int wiek) {
        if (wiek >= 0 && wiek <= 150) {
            this.wiek = wiek;
        }
    }

    // Metoda do wprowadzania danych
    public void wprowadzDane() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj imie: ");
        this.imie = scanner.nextLine();

        System.out.print("Podaj nazwisko: ");
        this.nazwisko = scanner.nextLine();

        System.out.print("Podaj wiek: ");
        this.wiek = scanner.nextInt();
    }

    // Metoda wyswietlajaca
    public void wyswietl() {
        System.out.println("Osoba: " + imie + " " + nazwisko + ", wiek: " + wiek);
    }
}
