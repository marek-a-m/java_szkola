package java_szkola.lab4;


public class Zad5_Pojazd {
    public static void main(String[] args) {
        System.out.println("=== HIERARCHIA KLAS - POJAZDY ===\n");

        // Tworzenie samochodu
        System.out.println("--- Samochod ---");
        Samochod samochod = new Samochod("Toyota", 2020, 5, "benzyna");
        samochod.wyswietl();

        // Tworzenie motocykla
        System.out.println("\n--- Motocykl ---");
        Motocykl motocykl = new Motocykl("Honda", 2022, "lancuchowy", 600);
        motocykl.wyswietl();

        // Rzutowanie w gore (upcasting) - automatyczne
        System.out.println("\n--- Rzutowanie w gore (upcasting) ---");
        Pojazd pojazd1 = samochod;  // Samochod -> Pojazd
        Pojazd pojazd2 = motocykl;  // Motocykl -> Pojazd

        System.out.println("Samochod jako Pojazd:");
        pojazd1.wyswietl();

        System.out.println("\nMotocykl jako Pojazd:");
        pojazd2.wyswietl();

        // Tablica pojazdow - polimorfizm
        System.out.println("\n--- Polimorfizm - tablica pojazdow ---");
        Pojazd[] pojazdy = new Pojazd[3];
        pojazdy[0] = new Samochod("Ford", 2019, 4, "diesel");
        pojazdy[1] = new Motocykl("Yamaha", 2021, "pasowy", 1000);
        pojazdy[2] = new Samochod("BMW", 2023, 2, "elektryczny");

        for (Pojazd p : pojazdy) {
            System.out.println("\n" + p.getMarka() + " (" + p.getRokProdukcji() + ")");
            p.wyswietl();
        }

        // Rzutowanie w dol (downcasting) - wymaga sprawdzenia
        System.out.println("\n--- Rzutowanie w dol (downcasting) ---");

        for (Pojazd p : pojazdy) {
            if (p instanceof Samochod) {
                Samochod s = (Samochod) p;
                System.out.println(s.getMarka() + " - Samochod, drzwi: " + s.getLiczbaDrzwi());
            } else if (p instanceof Motocykl) {
                Motocykl m = (Motocykl) p;
                System.out.println(m.getMarka() + " - Motocykl, pojemnosc: " + m.getPojemnoscSilnika() + "cc");
            }
        }

        // Sprawdzanie typu - instanceof
        System.out.println("\n--- Sprawdzanie typu (instanceof) ---");
        System.out.println("samochod instanceof Samochod: " + (samochod instanceof Samochod));
        System.out.println("samochod instanceof Pojazd: " + (samochod instanceof Pojazd));
        System.out.println("pojazd2 instanceof Samochod: " + (pojazd2 instanceof Samochod));
        System.out.println("pojazd1 instanceof Samochod: " + (pojazd1 instanceof Samochod));
    }
}

// Klasa bazowa Pojazd
class Pojazd {
    private String marka;
    private int rokProdukcji;

    // Konstruktor
    public Pojazd(String marka, int rokProdukcji) {
        this.marka = marka;
        this.rokProdukcji = rokProdukcji;
    }

    // Gettery
    public String getMarka() {
        return marka;
    }

    public int getRokProdukcji() {
        return rokProdukcji;
    }

    // Settery
    public void setMarka(String marka) {
        this.marka = marka;
    }

    public void setRokProdukcji(int rokProdukcji) {
        this.rokProdukcji = rokProdukcji;
    }

    // Metoda wyswietlajaca
    public void wyswietl() {
        System.out.println("Marka: " + marka);
        System.out.println("Rok produkcji: " + rokProdukcji);
    }
}

// Klasa Samochod dziedziczaca po Pojazd
class Samochod extends Pojazd {
    private int liczbaDrzwi;
    private String typSilnika;

    // Konstruktor
    public Samochod(String marka, int rokProdukcji, int liczbaDrzwi, String typSilnika) {
        super(marka, rokProdukcji);
        this.liczbaDrzwi = liczbaDrzwi;
        this.typSilnika = typSilnika;
    }

    // Gettery
    public int getLiczbaDrzwi() {
        return liczbaDrzwi;
    }

    public String getTypSilnika() {
        return typSilnika;
    }

    // Settery
    public void setLiczbaDrzwi(int liczbaDrzwi) {
        this.liczbaDrzwi = liczbaDrzwi;
    }

    public void setTypSilnika(String typSilnika) {
        this.typSilnika = typSilnika;
    }

    // Nadpisanie metody wyswietl
    @Override
    public void wyswietl() {
        super.wyswietl();
        System.out.println("Liczba drzwi: " + liczbaDrzwi);
        System.out.println("Typ silnika: " + typSilnika);
    }
}

// Klasa Motocykl dziedziczaca po Pojazd
class Motocykl extends Pojazd {
    private String typNapedu;
    private int pojemnoscSilnika;

    // Konstruktor
    public Motocykl(String marka, int rokProdukcji, String typNapedu, int pojemnoscSilnika) {
        super(marka, rokProdukcji);
        this.typNapedu = typNapedu;
        this.pojemnoscSilnika = pojemnoscSilnika;
    }

    // Gettery
    public String getTypNapedu() {
        return typNapedu;
    }

    public int getPojemnoscSilnika() {
        return pojemnoscSilnika;
    }

    // Settery
    public void setTypNapedu(String typNapedu) {
        this.typNapedu = typNapedu;
    }

    public void setPojemnoscSilnika(int pojemnoscSilnika) {
        this.pojemnoscSilnika = pojemnoscSilnika;
    }

    // Nadpisanie metody wyswietl
    @Override
    public void wyswietl() {
        super.wyswietl();
        System.out.println("Typ napedu: " + typNapedu);
        System.out.println("Pojemnosc silnika: " + pojemnoscSilnika + " cc");
    }
}
