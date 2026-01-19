package java_szkola.lab3;

/**
 * Zadanie 13: Klasa Car z tablica obiektow
 */
public class Zad13_Car {
    public static void main(String[] args) {
        System.out.println("=== KLASA CAR ===\n");

        // Tworzenie obiektow przez konstruktor
        System.out.println("--- Tworzenie samochodow ---");
        Car car1 = new Car("Toyota", "Corolla", 2020, "Czerwony", 5, 1.8, 85000);
        Car car2 = new Car("BMW", "M3", 2022, "Czarny", 4, 3.0, 250000);
        Car car3 = new Car("Ford", "Focus", 2018, "Niebieski", 5, 1.6, 55000);

        // Wyswietlanie pojedynczego samochodu
        System.out.println("Pierwszy samochod:");
        car1.wyswietlInformacje();

        // Tablica samochodow
        System.out.println("\n--- Tablica samochodow ---");
        Car[] garaz = new Car[5];
        garaz[0] = car1;
        garaz[1] = car2;
        garaz[2] = car3;
        garaz[3] = new Car("Audi", "A4", 2021, "Srebrny", 4, 2.0, 180000);
        garaz[4] = new Car("Honda", "Civic", 2019, "Bialy", 5, 1.5, 75000);

        // Iteracja przez tablice
        System.out.println("Lista wszystkich samochodow w garazu:\n");
        for (int i = 0; i < garaz.length; i++) {
            System.out.println("Samochod #" + (i + 1) + ":");
            garaz[i].wyswietlInformacje();
            System.out.println();
        }

        // Podsumowanie
        System.out.println("--- Podsumowanie ---");
        double sumaWartosci = 0;
        for (Car c : garaz) {
            sumaWartosci += c.getCena();
        }
        System.out.println("Liczba samochodow: " + garaz.length);
        System.out.println("Laczna wartosc: " + sumaWartosci + " zl");
        System.out.printf("Srednia cena: %.2f zl%n", sumaWartosci / garaz.length);
    }
}

class Car {
    private String marka;
    private String model;
    private int rokProdukcji;
    private String kolor;
    private int liczbaDrzwi;
    private double pojemnoscSilnika;
    private double cena;

    // Konstruktor przyjmujacy wszystkie parametry
    public Car(String marka, String model, int rokProdukcji, String kolor,
               int liczbaDrzwi, double pojemnoscSilnika, double cena) {
        this.marka = marka;
        this.model = model;
        this.rokProdukcji = rokProdukcji;
        this.kolor = kolor;
        this.liczbaDrzwi = liczbaDrzwi;
        this.pojemnoscSilnika = pojemnoscSilnika;
        this.cena = cena;
    }

    // Gettery
    public String getMarka() { return marka; }
    public String getModel() { return model; }
    public int getRokProdukcji() { return rokProdukcji; }
    public String getKolor() { return kolor; }
    public int getLiczbaDrzwi() { return liczbaDrzwi; }
    public double getPojemnoscSilnika() { return pojemnoscSilnika; }
    public double getCena() { return cena; }

    // Settery
    public void setMarka(String marka) { this.marka = marka; }
    public void setModel(String model) { this.model = model; }
    public void setRokProdukcji(int rok) { this.rokProdukcji = rok; }
    public void setKolor(String kolor) { this.kolor = kolor; }
    public void setLiczbaDrzwi(int drzwi) { this.liczbaDrzwi = drzwi; }
    public void setPojemnoscSilnika(double pojemnosc) { this.pojemnoscSilnika = pojemnosc; }
    public void setCena(double cena) { this.cena = cena; }

    // Metoda wyswietlajaca informacje
    public void wyswietlInformacje() {
        System.out.println("Marka: " + marka);
        System.out.println("Model: " + model);
        System.out.println("Rok produkcji: " + rokProdukcji);
        System.out.println("Kolor: " + kolor);
        System.out.println("Liczba drzwi: " + liczbaDrzwi);
        System.out.println("Pojemnosc silnika: " + pojemnoscSilnika + " L");
        System.out.println("Cena: " + cena + " zl");
    }

    @Override
    public String toString() {
        return marka + " " + model + " (" + rokProdukcji + ") - " + cena + " zl";
    }
}
