/**
 * Zadanie 1: Zapoznanie się z dokumentacją klasy Math
 * Demonstracja najważniejszych metod klasy Math
 */
public class Zad1_Math {
    public static void main(String[] args) {
        System.out.println("=== KLASA MATH - DEMONSTRACJA ===\n");

        // Stałe
        System.out.println("--- Stałe ---");
        System.out.println("Math.PI = " + Math.PI);
        System.out.println("Math.E = " + Math.E);

        // Wartość bezwzględna
        System.out.println("\n--- Wartość bezwzględna (abs) ---");
        System.out.println("Math.abs(-5) = " + Math.abs(-5));
        System.out.println("Math.abs(-3.14) = " + Math.abs(-3.14));

        // Zaokrąglanie
        System.out.println("\n--- Zaokrąglanie ---");
        System.out.println("Math.round(3.4) = " + Math.round(3.4));
        System.out.println("Math.round(3.5) = " + Math.round(3.5));
        System.out.println("Math.ceil(3.1) = " + Math.ceil(3.1));   // zaokrąglenie w górę
        System.out.println("Math.floor(3.9) = " + Math.floor(3.9)); // zaokrąglenie w dół

        // Potęgowanie i pierwiastki
        System.out.println("\n--- Potęgowanie i pierwiastki ---");
        System.out.println("Math.pow(2, 3) = " + Math.pow(2, 3));     // 2^3 = 8
        System.out.println("Math.sqrt(16) = " + Math.sqrt(16));       // √16 = 4
        System.out.println("Math.cbrt(27) = " + Math.cbrt(27));       // ³√27 = 3

        // Min i Max
        System.out.println("\n--- Min i Max ---");
        System.out.println("Math.max(10, 20) = " + Math.max(10, 20));
        System.out.println("Math.min(10, 20) = " + Math.min(10, 20));

        // Funkcje trygonometryczne
        System.out.println("\n--- Funkcje trygonometryczne ---");
        System.out.println("Math.sin(Math.PI/2) = " + Math.sin(Math.PI / 2));  // sin(90°) = 1
        System.out.println("Math.cos(0) = " + Math.cos(0));                     // cos(0°) = 1
        System.out.println("Math.tan(Math.PI/4) = " + Math.tan(Math.PI / 4));  // tan(45°) = 1

        // Konwersja stopni i radianów
        System.out.println("\n--- Konwersja kątów ---");
        System.out.println("Math.toRadians(180) = " + Math.toRadians(180));
        System.out.println("Math.toDegrees(Math.PI) = " + Math.toDegrees(Math.PI));

        // Logarytmy
        System.out.println("\n--- Logarytmy ---");
        System.out.println("Math.log(Math.E) = " + Math.log(Math.E));     // ln(e) = 1
        System.out.println("Math.log10(100) = " + Math.log10(100));       // log10(100) = 2

        // Liczby losowe
        System.out.println("\n--- Liczby losowe ---");
        System.out.println("Math.random() = " + Math.random());  // losowa z [0, 1)
        System.out.println("Losowa int 1-10: " + (int)(Math.random() * 10 + 1));

        // Znak liczby
        System.out.println("\n--- Znak liczby (signum) ---");
        System.out.println("Math.signum(-5) = " + Math.signum(-5));  // -1
        System.out.println("Math.signum(0) = " + Math.signum(0));    // 0
        System.out.println("Math.signum(5) = " + Math.signum(5));    // 1
    }
}
