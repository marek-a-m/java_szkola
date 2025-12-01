/**
 * Zadanie 5: Testowanie działania operatorów oraz ustalenie ich kolejności (priorytetów)
 */
public class Zad5_Operatory {
    public static void main(String[] args) {
        System.out.println("=== OPERATORY I ICH KOLEJNOŚĆ ===\n");

        // 1. Operatory arytmetyczne
        System.out.println("--- 1. Operatory arytmetyczne ---");
        int a = 10, b = 3;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        // 2. Operatory relacyjne (porównania)
        System.out.println("\n--- 2. Operatory relacyjne ---");
        int p = 5, q = 8;
        System.out.println("p = " + p + ", q = " + q);
        System.out.println("p == q: " + (p == q));
        System.out.println("p != q: " + (p != q));
        System.out.println("p > q: " + (p > q));
        System.out.println("p < q: " + (p < q));

        // 3. Operatory logiczne
        System.out.println("\n--- 3. Operatory logiczne ---");
        boolean t = true, f = false;
        System.out.println("t = " + t + ", f = " + f);
        System.out.println("t && f (AND): " + (t && f));
        System.out.println("t || f (OR): " + (t || f));
        System.out.println("!t (NOT): " + (!t));

        // 4. KOLEJNOŚĆ OPERATORÓW (PRIORYTETY)
        System.out.println("\n--- 4. KOLEJNOŚĆ OPERATORÓW ---");

        // Mnożenie przed dodawaniem
        int wynik1 = 2 + 3 * 4;
        System.out.println("2 + 3 * 4 = " + wynik1 + " (mnożenie przed dodawaniem)");

        // Nawiasy zmieniają kolejność
        int wynik2 = (2 + 3) * 4;
        System.out.println("(2 + 3) * 4 = " + wynik2 + " (nawiasy zmieniają kolejność)");

        // AND przed OR
        boolean wynik3 = true || false && false;
        System.out.println("true || false && false = " + wynik3 + " (AND przed OR)");

        // Złożony przykład
        int wynik4 = 10 + 5 * 2 - 8 / 4;
        System.out.println("10 + 5 * 2 - 8 / 4 = " + wynik4);

        // Tabela priorytetów
        System.out.println("\n--- TABELA PRIORYTETÓW (od najwyższego) ---");
        System.out.println("1. ()           - nawiasy");
        System.out.println("2. * / %        - mnożenie, dzielenie");
        System.out.println("3. + -          - dodawanie, odejmowanie");
        System.out.println("4. < <= > >=    - porównania");
        System.out.println("5. == !=        - równość");
        System.out.println("6. &&           - logiczne AND");
        System.out.println("7. ||           - logiczne OR");
        System.out.println("8. =            - przypisanie");
    }
}
