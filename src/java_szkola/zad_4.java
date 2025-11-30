/**
 * Zadanie 4: Testowanie metod klas opakowujacych (wrapper classes)
 */
public class zad_4 {
    public static void main(String[] args) {
        System.out.println("=== Boolean ===");
        Boolean b1 = Boolean.valueOf(true);
        Boolean b2 = Boolean.parseBoolean("true");
        System.out.println("valueOf(true): " + b1);
        System.out.println("parseBoolean(\"true\"): " + b2);
        System.out.println("toString(): " + b1.toString());
        System.out.println("compareTo: " + b1.compareTo(false));

        System.out.println("\n=== Character ===");
        Character c1 = Character.valueOf('A');
        System.out.println("valueOf('A'): " + c1);
        System.out.println("isLetter('A'): " + Character.isLetter('A'));
        System.out.println("isDigit('5'): " + Character.isDigit('5'));
        System.out.println("toLowerCase('A'): " + Character.toLowerCase('A'));
        System.out.println("toUpperCase('b'): " + Character.toUpperCase('b'));

        System.out.println("\n=== Byte ===");
        Byte byte1 = Byte.valueOf((byte) 100);
        Byte byte2 = Byte.parseByte("50");
        System.out.println("valueOf(100): " + byte1);
        System.out.println("parseByte(\"50\"): " + byte2);
        System.out.println("MAX_VALUE: " + Byte.MAX_VALUE);
        System.out.println("MIN_VALUE: " + Byte.MIN_VALUE);

        System.out.println("\n=== Short ===");
        Short s1 = Short.valueOf((short) 1000);
        Short s2 = Short.parseShort("500");
        System.out.println("valueOf(1000): " + s1);
        System.out.println("parseShort(\"500\"): " + s2);
        System.out.println("MAX_VALUE: " + Short.MAX_VALUE);

        System.out.println("\n=== Integer ===");
        Integer i1 = Integer.valueOf(12345);
        Integer i2 = Integer.parseInt("999");
        System.out.println("valueOf(12345): " + i1);
        System.out.println("parseInt(\"999\"): " + i2);
        System.out.println("toBinaryString(10): " + Integer.toBinaryString(10));
        System.out.println("toHexString(255): " + Integer.toHexString(255));
        System.out.println("max(5, 10): " + Integer.max(5, 10));

        System.out.println("\n=== Long ===");
        Long l1 = Long.valueOf(123456789L);
        Long l2 = Long.parseLong("999999");
        System.out.println("valueOf(123456789): " + l1);
        System.out.println("parseLong(\"999999\"): " + l2);
        System.out.println("MAX_VALUE: " + Long.MAX_VALUE);

        System.out.println("\n=== Float ===");
        Float f1 = Float.valueOf(3.14f);
        Float f2 = Float.parseFloat("2.718");
        System.out.println("valueOf(3.14): " + f1);
        System.out.println("parseFloat(\"2.718\"): " + f2);
        System.out.println("isNaN(0.0/0.0): " + Float.isNaN(0.0f / 0.0f));
        System.out.println("isInfinite(1.0/0.0): " + Float.isInfinite(1.0f / 0.0f));

        System.out.println("\n=== Double ===");
        Double d1 = Double.valueOf(3.14159265);
        Double d2 = Double.parseDouble("2.71828");
        System.out.println("valueOf(3.14159265): " + d1);
        System.out.println("parseDouble(\"2.71828\"): " + d2);
        System.out.println("max(1.5, 2.5): " + Double.max(1.5, 2.5));
        System.out.println("compare(1.0, 2.0): " + Double.compare(1.0, 2.0));
    }
}
