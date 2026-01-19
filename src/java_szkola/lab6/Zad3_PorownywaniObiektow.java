package java_szkola.lab6;

class Punkt {
    private int x;
    private int y;

    public Punkt(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        Punkt other = (Punkt) obj;
        return this.x == other.x && this.y == other.y;
    }

    @Override
    public int hashCode() {
        return 31 * x + y;
    }

    @Override
    public String toString() {
        return "Punkt(" + x + ", " + y + ")";
    }
}

class Prostokat {
    private Punkt lewyGorny;
    private Punkt prawyDolny;

    public Prostokat(Punkt lg, Punkt pd) {
        this.lewyGorny = lg;
        this.prawyDolny = pd;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Prostokat other = (Prostokat) obj;
        return lewyGorny.equals(other.lewyGorny) && prawyDolny.equals(other.prawyDolny);
    }

    @Override
    public int hashCode() {
        return 31 * lewyGorny.hashCode() + prawyDolny.hashCode();
    }

    @Override
    public String toString() {
        return "Prostokat[" + lewyGorny + " -> " + prawyDolny + "]";
    }
}

public class Zad3_PorownywaniObiektow {
    public static void main(String[] args) {
        System.out.println("=== POROWNYWANIE OBIEKTOW ===\n");

        System.out.println("--- Porownywanie referencji (==) ---");
        Punkt p1 = new Punkt(5, 10);
        Punkt p2 = new Punkt(5, 10);
        Punkt p3 = p1;

        System.out.println("p1: " + p1);
        System.out.println("p2: " + p2);
        System.out.println("p3: " + p3);
        System.out.println("p1 == p2: " + (p1 == p2));
        System.out.println("p1 == p3: " + (p1 == p3));

        System.out.println("\n--- Porownywanie zawartosci (equals) ---");
        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("p1.equals(p3): " + p1.equals(p3));

        Punkt p4 = new Punkt(1, 2);
        System.out.println("p1.equals(p4): " + p1.equals(p4));

        System.out.println("\n--- hashCode() ---");
        System.out.println("p1.hashCode(): " + p1.hashCode());
        System.out.println("p2.hashCode(): " + p2.hashCode());
        System.out.println("p4.hashCode(): " + p4.hashCode());
        System.out.println("Rowne obiekty maja rowny hash: " + (p1.hashCode() == p2.hashCode()));

        System.out.println("\n--- Porownywanie zlozonych obiektow ---");
        Prostokat r1 = new Prostokat(new Punkt(0, 10), new Punkt(10, 0));
        Prostokat r2 = new Prostokat(new Punkt(0, 10), new Punkt(10, 0));
        Prostokat r3 = new Prostokat(new Punkt(0, 0), new Punkt(5, 5));

        System.out.println("r1: " + r1);
        System.out.println("r2: " + r2);
        System.out.println("r3: " + r3);
        System.out.println("r1.equals(r2): " + r1.equals(r2));
        System.out.println("r1.equals(r3): " + r1.equals(r3));

        System.out.println("\n--- Porownywanie z null ---");
        System.out.println("p1.equals(null): " + p1.equals(null));

        System.out.println("\n--- Porownywanie roznych typow ---");
        System.out.println("p1.equals(\"tekst\"): " + p1.equals("tekst"));
    }
}
