package java_szkola.lab6;

class Pojazd {
    protected String nazwa;

    public Pojazd(String nazwa) {
        this.nazwa = nazwa;
    }

    public void uruchom() {
        System.out.println("Uruchamiam pojazd: " + nazwa);
    }

    public void zatrzymaj() {
        System.out.println("Zatrzymuje pojazd: " + nazwa);
    }

    public String toString() {
        return "Pojazd: " + nazwa;
    }
}

class Rower extends Pojazd {
    public Rower(String nazwa) {
        super(nazwa);
    }

    @Override
    public void uruchom() {
        System.out.println("Wsiadam na rower " + nazwa + " i zaczynam pedalowac");
    }

    @Override
    public void zatrzymaj() {
        System.out.println("Hamuje rower " + nazwa + " nogami");
    }

    @Override
    public String toString() {
        return "Rower: " + nazwa;
    }
}

class Motocykl extends Pojazd {
    public Motocykl(String nazwa) {
        super(nazwa);
    }

    @Override
    public void uruchom() {
        System.out.println("Odpalam silnik motocykla " + nazwa);
    }

    @Override
    public void zatrzymaj() {
        System.out.println("Hamuje motocykl " + nazwa + " hamulcami tarczowymi");
    }

    @Override
    public String toString() {
        return "Motocykl: " + nazwa;
    }
}

class Samochod extends Pojazd {
    public Samochod(String nazwa) {
        super(nazwa);
    }

    @Override
    public void uruchom() {
        System.out.println("Przekrecam kluczyk i uruchamiam samochod " + nazwa);
    }

    @Override
    public void zatrzymaj() {
        System.out.println("Wciskam pedal hamulca w samochodzie " + nazwa);
    }

    @Override
    public String toString() {
        return "Samochod: " + nazwa;
    }
}

public class Zad2_TablicaPolimorfizm {
    public static void main(String[] args) {
        System.out.println("=== TABLICA POLIMORFICZNA ===\n");

        Pojazd[] pojazdy = {
            new Rower("Giant"),
            new Motocykl("Honda CBR"),
            new Samochod("Toyota Corolla"),
            new Rower("Kross"),
            new Samochod("BMW X5")
        };

        System.out.println("--- Uruchamianie wszystkich pojazdow ---");
        for (Pojazd p : pojazdy) {
            p.uruchom();
        }

        System.out.println("\n--- Zatrzymywanie wszystkich pojazdow ---");
        for (Pojazd p : pojazdy) {
            p.zatrzymaj();
        }

        System.out.println("\n--- Metoda toString() ---");
        for (Pojazd p : pojazdy) {
            System.out.println(p.toString());
        }

        System.out.println("\n--- Sprawdzanie typow (instanceof) ---");
        for (Pojazd p : pojazdy) {
            if (p instanceof Rower) {
                System.out.println(p.nazwa + " to Rower");
            } else if (p instanceof Motocykl) {
                System.out.println(p.nazwa + " to Motocykl");
            } else if (p instanceof Samochod) {
                System.out.println(p.nazwa + " to Samochod");
            }
        }
    }
}
