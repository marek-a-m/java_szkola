/**
 * Zadanie 6: Porównanie działania operatora == i metody equals()
 */
public class Zad6_EqualsVsOperator {
    public static void main(String[] args) {
        System.out.println("=== OPERATOR == VS METODA equals() ===\n");

        // 1. String - literały
        System.out.println("--- 1. String - literały ---");
        String s1 = "Hello";
        String s2 = "Hello";
        System.out.println("s1 == s2: " + (s1 == s2));
        System.out.println("s1.equals(s2): " + s1.equals(s2));

        // 2. String - new
        System.out.println("\n--- 2. String - new ---");
        String s3 = new String("Hello");
        String s4 = new String("Hello");
        System.out.println("s3 == s4: " + (s3 == s4));
        System.out.println("s3.equals(s4): " + s3.equals(s4));

    }
}
