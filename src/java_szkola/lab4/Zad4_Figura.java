package java_szkola.lab4;


public class Zad4_Figura {
    public static void main(String[] args) {
        System.out.println("=== HIERARCHIA KLAS - FIGURY ===\n");

        // Tworzenie kwadratu
        System.out.println("--- Kwadrat ---");
        Kwadrat kwadrat = new Kwadrat("Kwadrat", "czerwony", 5.0);
        kwadrat.wyswietl();
        System.out.println("Pole: " + kwadrat.obliczPole());
        System.out.println("Obwod: " + kwadrat.obliczObwod());

        // Tworzenie kola
        System.out.println("\n--- Kolo ---");
        Kolo kolo = new Kolo("Kolo", "niebieski", 3.0);
        kolo.wyswietl();
        System.out.printf("Pole: %.2f%n", kolo.obliczPole());
        System.out.printf("Obwod: %.2f%n", kolo.obliczObwod());

        // Drugi kwadrat
        System.out.println("\n--- Drugi kwadrat ---");
        Kwadrat kwadrat2 = new Kwadrat("Kwadrat2", "zielony", 10.0);
        kwadrat2.wyswietl();
        System.out.println("Pole: " + kwadrat2.obliczPole());
        System.out.println("Obwod: " + kwadrat2.obliczObwod());

        // Polimorfizm - tablica figur
        System.out.println("\n--- Polimorfizm ---");
        Figura[] figury = new Figura[3];
        figury[0] = kwadrat;
        figury[1] = kolo;
        figury[2] = kwadrat2;

        for (Figura f : figury) {
            System.out.println("\n" + f.getNazwa() + " (" + f.getKolor() + ")");
            System.out.printf("  Pole: %.2f%n", f.obliczPole());
            System.out.printf("  Obwod: %.2f%n", f.obliczObwod());
        }
    }
}

// Klasa bazowa Figura
class Figura {
    private String nazwa;
    private String kolor;

    // Konstruktor
    public Figura(String nazwa, String kolor) {
        this.nazwa = nazwa;
        this.kolor = kolor;
    }

    // Gettery
    public String getNazwa() {
        return nazwa;
    }

    public String getKolor() {
        return kolor;
    }

    // Settery
    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public void setKolor(String kolor) {
        this.kolor = kolor;
    }

    // Metody do nadpisania w podklasach
    public double obliczPole() {
        return 0;
    }

    public double obliczObwod() {
        return 0;
    }

    // Metoda wyswietlajaca
    public void wyswietl() {
        System.out.println("Figura: " + nazwa);
        System.out.println("Kolor: " + kolor);
    }
}

// Klasa Kwadrat dziedziczaca po Figura
class Kwadrat extends Figura {
    private double bok;

    // Konstruktor
    public Kwadrat(String nazwa, String kolor, double bok) {
        super(nazwa, kolor);
        this.bok = bok;
    }

    // Getter i setter dla boku
    public double getBok() {
        return bok;
    }

    public void setBok(double bok) {
        if (bok > 0) {
            this.bok = bok;
        }
    }

    // Nadpisanie metod
    @Override
    public double obliczPole() {
        return bok * bok;
    }

    @Override
    public double obliczObwod() {
        return 4 * bok;
    }

    @Override
    public void wyswietl() {
        super.wyswietl();
        System.out.println("Bok: " + bok);
    }
}

// Klasa Kolo dziedziczaca po Figura
class Kolo extends Figura {
    private double promien;

    // Konstruktor
    public Kolo(String nazwa, String kolor, double promien) {
        super(nazwa, kolor);
        this.promien = promien;
    }

    // Getter i setter dla promienia
    public double getPromien() {
        return promien;
    }

    public void setPromien(double promien) {
        if (promien > 0) {
            this.promien = promien;
        }
    }

    // Nadpisanie metod
    @Override
    public double obliczPole() {
        return Math.PI * promien * promien;
    }

    @Override
    public double obliczObwod() {
        return 2 * Math.PI * promien;
    }

    @Override
    public void wyswietl() {
        super.wyswietl();
        System.out.println("Promien: " + promien);
    }
}
