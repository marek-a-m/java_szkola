/**
 * Zadanie 2: Dane studenta + wynik funkcji kwadratowej jako część numeru albumu
 */
public class zad_2 {
    public static void main(String[] args) {
        // Dane studenta
        String imie = "Jan";
        String nazwisko = "Kowalski";
        int numerAlbumu = 123456;
        String kierunek = "Informatyka";
        int rokStudiow = 2;

        // Parametry funkcji kwadratowej
        double a = 1;
        double b = 2;
        double c = 1;
        double x = 3;

        double wynik = a * x * x + b * x + c;

        // Wynik jako część numeru albumu (ostatnia cyfra)
        int ostatniaCyfra = numerAlbumu % 10;

        System.out.println("=== Dane studenta ===");
        System.out.println("Imie: " + imie);
        System.out.println("Nazwisko: " + nazwisko);
        System.out.println("Numer albumu: " + numerAlbumu);
        System.out.println("Kierunek: " + kierunek);
        System.out.println("Rok studiow: " + rokStudiow);
        System.out.println();
        System.out.println("=== Funkcja kwadratowa ===");
        System.out.println("f(x) = " + a + "x^2 + " + b + "x + " + c);
        System.out.println("Wynik f(" + x + ") = " + wynik);
        System.out.println("Ostatnia cyfra numeru albumu: " + ostatniaCyfra);
    }
}
