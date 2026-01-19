package java_szkola.lab3;

/**
 * Zadanie 15: Operacje arytmetyczne na liczbach z parametrow
 * Uruchomienie: java Zad15_ArgsArytmetyka 10 5
 */
public class Zad15_ArgsArytmetyka {
    public static void main(String[] args) {
        System.out.println("=== ARYTMETYKA Z PARAMETROW ===\n");

        // Sprawdzenie liczby argumentow
        if (args.length < 2) {
            System.out.println("Uzycie: java Zad15_ArgsArytmetyka <liczba1> <liczba2>");
            System.out.println("Przyklad: java Zad15_ArgsArytmetyka 10 5");
            System.out.println("\n--- Demo z wartosciami domyslnymi (10, 5) ---\n");
            args = new String[]{"10", "5"};
        }

        try {
            // Parsowanie argumentow
            double a = Double.parseDouble(args[0]);
            double b = Double.parseDouble(args[1]);

            System.out.println("Liczba 1: " + a);
            System.out.println("Liczba 2: " + b);
            System.out.println();

            // Operacje arytmetyczne
            System.out.println("--- Operacje arytmetyczne ---");
            System.out.println("Dodawanie:    " + a + " + " + b + " = " + (a + b));
            System.out.println("Odejmowanie:  " + a + " - " + b + " = " + (a - b));
            System.out.println("Mnozenie:     " + a + " * " + b + " = " + (a * b));

            if (b != 0) {
                System.out.println("Dzielenie:    " + a + " / " + b + " = " + (a / b));
                System.out.println("Modulo:       " + a + " % " + b + " = " + (a % b));
            } else {
                System.out.println("Dzielenie:    Nie mozna dzielic przez zero!");
            }

            System.out.println("\n--- Dodatkowe operacje ---");
            System.out.println("Potega:       " + a + " ^ " + b + " = " + Math.pow(a, b));
            System.out.println("Max:          max(" + a + ", " + b + ") = " + Math.max(a, b));
            System.out.println("Min:          min(" + a + ", " + b + ") = " + Math.min(a, b));
            System.out.println("Srednia:      (" + a + " + " + b + ") / 2 = " + ((a + b) / 2));

            // Jesli sa wiecej niz 2 argumenty
            if (args.length > 2) {
                System.out.println("\n--- Suma wszystkich argumentow ---");
                double suma = 0;
                for (String arg : args) {
                    suma += Double.parseDouble(arg);
                }
                System.out.println("Suma: " + suma);
            }

        } catch (NumberFormatException e) {
            System.out.println("Blad: Podane argumenty nie sa liczbami!");
            System.out.println("Uzycie: java Zad15_ArgsArytmetyka <liczba1> <liczba2>");
        }
    }
}
