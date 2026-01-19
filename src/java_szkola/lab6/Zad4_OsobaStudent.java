package java_szkola.lab6;

class Osoba {
    protected String imie;
    protected String nazwisko;

    public Osoba(String imie, String nazwisko) {
        this.imie = imie;
        this.nazwisko = nazwisko;
    }

    public String getImie() { return imie; }
    public String getNazwisko() { return nazwisko; }

    @Override
    public String toString() {
        return "Osoba: " + imie + " " + nazwisko;
    }
}

class Student extends Osoba {
    private int rokStudiow;

    public Student(String imie, String nazwisko, int rokStudiow) {
        super(imie, nazwisko);
        this.rokStudiow = rokStudiow;
    }

    public int getRokStudiow() { return rokStudiow; }

    @Override
    public String toString() {
        return "Student: " + imie + " " + nazwisko + ", rok studiow: " + rokStudiow;
    }
}

public class Zad4_OsobaStudent {
    public static void main(String[] args) {
        System.out.println("=== OSOBA I STUDENT ===\n");

        System.out.println("--- Obiekty klasy Osoba ---");
        Osoba o1 = new Osoba("Jan", "Kowalski");
        Osoba o2 = new Osoba("Anna", "Nowak");
        System.out.println(o1.toString());
        System.out.println(o2.toString());

        System.out.println("\n--- Obiekty klasy Student ---");
        Student s1 = new Student("Piotr", "Wisniewski", 2);
        Student s2 = new Student("Maria", "Zielinska", 4);
        System.out.println(s1.toString());
        System.out.println(s2.toString());

        System.out.println("\n--- Polimorfizm ---");
        Osoba[] osoby = {
            new Osoba("Adam", "Mickiewicz"),
            new Student("Juliusz", "Slowacki", 3),
            new Osoba("Henryk", "Sienkiewicz"),
            new Student("Boleslaw", "Prus", 1)
        };

        for (Osoba o : osoby) {
            System.out.println(o.toString());
        }

        System.out.println("\n--- Sprawdzanie typu ---");
        for (Osoba o : osoby) {
            if (o instanceof Student) {
                Student st = (Student) o;
                System.out.println(st.getImie() + " jest studentem " + st.getRokStudiow() + " roku");
            } else {
                System.out.println(o.getImie() + " nie jest studentem");
            }
        }
    }
}
