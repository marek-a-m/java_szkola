package java_szkola.lab4;

public class Zad3_Student {
    public static void main(String[] args) {
        System.out.println("=== KLASA STUDENT Z WALIDACJA ===\n");

        // Tworzenie studenta z poprawnymi danymi
        System.out.println("--- Tworzenie studenta ---");
        Student student1 = new Student("Adam", "Mickiewicz", "123456");
        student1.wyswietl();

        // Proba ustawienia blednego numeru indeksu
        System.out.println("\n--- Walidacja numeru indeksu ---");

        System.out.println("\nProba: '12345' (za krotki)");
        student1.setNumerIndeksu("12345");

        System.out.println("\nProba: '1234567' (za dlugi)");
        student1.setNumerIndeksu("1234567");

        System.out.println("\nProba: '12A456' (zawiera litery)");
        student1.setNumerIndeksu("12A456");

        System.out.println("\nProba: '654321' (poprawny)");
        student1.setNumerIndeksu("654321");

        System.out.println("\n--- Po zmianach ---");
        student1.wyswietl();

        // Walidacja imienia i nazwiska
        System.out.println("\n--- Walidacja imienia ---");

        System.out.println("\nProba pustego imienia:");
        student1.setImie("");

        System.out.println("\nProba: 'Jan123':");
        student1.setImie("Jan123");

        System.out.println("\nProba: 'Juliusz':");
        student1.setImie("Juliusz");

        System.out.println("\n--- Koncowy stan ---");
        student1.wyswietl();
    }
}

class Student {
    private String imie;
    private String nazwisko;
    private String numerIndeksu;

    // Konstruktor
    public Student(String imie, String nazwisko, String numerIndeksu) {
        setImie(imie);
        setNazwisko(nazwisko);
        setNumerIndeksu(numerIndeksu);
    }

    // Gettery
    public String getImie() {
        return imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public String getNumerIndeksu() {
        return numerIndeksu;
    }

    // Setter z walidacja - imie
    public void setImie(String imie) {
        if (imie == null || imie.isEmpty()) {
            System.out.println("Blad: imie nie moze byc puste");
            return;
        }
        if (!imie.matches("[a-zA-ZąćęłńóśźżĄĆĘŁŃÓŚŹŻ]+")) {
            System.out.println("Blad: imie moze zawierac tylko litery");
            return;
        }
        this.imie = imie;
        System.out.println("Ustawiono imie: " + imie);
    }

    // Setter z walidacja - nazwisko
    public void setNazwisko(String nazwisko) {
        if (nazwisko == null || nazwisko.isEmpty()) {
            System.out.println("Blad: nazwisko nie moze byc puste");
            return;
        }
        if (!nazwisko.matches("[a-zA-ZąćęłńóśźżĄĆĘŁŃÓŚŹŻ\\-]+")) {
            System.out.println("Blad: nazwisko moze zawierac tylko litery i myslnik");
            return;
        }
        this.nazwisko = nazwisko;
        System.out.println("Ustawiono nazwisko: " + nazwisko);
    }

    // Setter z walidacja - numer indeksu
    public void setNumerIndeksu(String numerIndeksu) {
        // Sprawdz czy nie jest pusty
        if (numerIndeksu == null || numerIndeksu.isEmpty()) {
            System.out.println("Blad: numer indeksu nie moze byc pusty");
            return;
        }

        // Sprawdz dlugosc (dokladnie 6 cyfr)
        if (numerIndeksu.length() != 6) {
            System.out.println("Blad: numer indeksu musi miec dokladnie 6 cyfr");
            return;
        }

        // Sprawdz czy sklada sie tylko z cyfr
        if (!numerIndeksu.matches("\\d+")) {
            System.out.println("Blad: numer indeksu moze zawierac tylko cyfry");
            return;
        }

        this.numerIndeksu = numerIndeksu;
        System.out.println("Ustawiono numer indeksu: " + numerIndeksu);
    }

    // Metoda wyswietlajaca
    public void wyswietl() {
        System.out.println("Student: " + imie + " " + nazwisko);
        System.out.println("Numer indeksu: " + numerIndeksu);
    }
}
