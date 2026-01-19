package java_szkola.lab3;

/**
 * Zadanie 6: Dokumentacja klasy Object
 * Metody: clone(), equals(), finalize(), toString()
 */
public class Zad6_KlasaObject {
    public static void main(String[] args) {
        
        System.out.println("=== DEMONSTRACJA ===\n");
        Object obj = new Object();
        System.out.println("new Object().toString(): " + obj.toString());
        System.out.println("new Object().hashCode(): " + obj.hashCode());
        System.out.println("new Object().getClass(): " + obj.getClass());

        Object obj2 = new Object();
        System.out.println("\nobj.equals(obj2): " + obj.equals(obj2));
        System.out.println("obj == obj2: " + (obj == obj2));

        Object obj3 = obj;
        System.out.println("obj.equals(obj3): " + obj.equals(obj3));
        System.out.println("obj == obj3: " + (obj == obj3));
    }
}
