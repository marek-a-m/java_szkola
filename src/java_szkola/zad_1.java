/**
 * Zadanie 1: Program liczący funkcję kwadratową ax^2 + bx + c
 */
public class zad_1 {
    public static void main(String[] args) {
        double a = 2;
        double b = 5;
        double c = -3;
        double x = 4;

        double wynik = a * x * x + b * x + c;

        System.out.println("Funkcja kwadratowa: f(x) = " + a + "x^2 + " + b + "x + " + c);
        System.out.println("Dla x = " + x);
        System.out.println("Wynik: f(" + x + ") = " + wynik);
    }
}
