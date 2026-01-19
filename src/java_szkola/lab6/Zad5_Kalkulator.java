package java_szkola.lab6;

class Kalkulator {
    public int dodaj(int a, int b) {
        return a + b;
    }

    public double dodaj(double a, double b) {
        return a + b;
    }

    public int dodaj(int a, int b, int c) {
        return a + b + c;
    }

    public int odejmij(int a, int b) {
        return a - b;
    }

    public double odejmij(double a, double b) {
        return a - b;
    }

    public int pomnoz(int a, int b) {
        return a * b;
    }

    public double pomnoz(double a, double b) {
        return a * b;
    }

    public int podziel(int a, int b) {
        if (b == 0) {
            System.out.println("Blad: dzielenie przez zero!");
            return 0;
        }
        return a / b;
    }

    public double podziel(double a, double b) {
        if (b == 0) {
            System.out.println("Blad: dzielenie przez zero!");
            return 0;
        }
        return a / b;
    }

    public int potega(int podstawa, int wykladnik) {
        int wynik = 1;
        for (int i = 0; i < wykladnik; i++) {
            wynik *= podstawa;
        }
        return wynik;
    }

    public double potega(double podstawa, int wykladnik) {
        return Math.pow(podstawa, wykladnik);
    }

    public double potega(double podstawa, double wykladnik) {
        return Math.pow(podstawa, wykladnik);
    }
}

public class Zad5_Kalkulator {
    public static void main(String[] args) {
        System.out.println("=== KALKULATOR Z PRZECIAZONYMI METODAMI ===\n");

        Kalkulator kalk = new Kalkulator();

        System.out.println("--- Dodawanie ---");
        System.out.println("dodaj(5, 3) = " + kalk.dodaj(5, 3));
        System.out.println("dodaj(2.5, 3.7) = " + kalk.dodaj(2.5, 3.7));
        System.out.println("dodaj(1, 2, 3) = " + kalk.dodaj(1, 2, 3));

        System.out.println("\n--- Odejmowanie ---");
        System.out.println("odejmij(10, 4) = " + kalk.odejmij(10, 4));
        System.out.println("odejmij(5.5, 2.3) = " + kalk.odejmij(5.5, 2.3));

        System.out.println("\n--- Mnozenie ---");
        System.out.println("pomnoz(6, 7) = " + kalk.pomnoz(6, 7));
        System.out.println("pomnoz(3.5, 2.0) = " + kalk.pomnoz(3.5, 2.0));

        System.out.println("\n--- Dzielenie ---");
        System.out.println("podziel(15, 3) = " + kalk.podziel(15, 3));
        System.out.println("podziel(7.5, 2.5) = " + kalk.podziel(7.5, 2.5));
        System.out.println("podziel(10, 0) = " + kalk.podziel(10, 0));

        System.out.println("\n--- Potegowanie ---");
        System.out.println("potega(2, 8) = " + kalk.potega(2, 8));
        System.out.println("potega(3.0, 4) = " + kalk.potega(3.0, 4));
        System.out.println("potega(2.0, 0.5) = " + kalk.potega(2.0, 0.5));
        System.out.println("potega(27.0, 1.0/3.0) = " + kalk.potega(27.0, 1.0/3.0));
    }
}
