# Sprawozdanie z Laboratorium 4
## Programowanie obiektowe - enkapsulacja, dziedziczenie, polimorfizm

---

## Zadanie 1: Klasa Osoba

### Cel
Stworzenie klasy z prywatnymi polami, metodami dostępowymi (gettery/settery) oraz metodą do wprowadzania danych.

### Kod źródłowy
**Plik:** Zad1_Osoba.java

```java
class Osoba {
    // Prywatne pola
    private String imie;
    private String nazwisko;
    private int wiek;

    // Konstruktor domyslny
    public Osoba() {
        this.imie = "";
        this.nazwisko = "";
        this.wiek = 0;
    }

    // Konstruktor z parametrami
    public Osoba(String imie, String nazwisko, int wiek) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.wiek = wiek;
    }

    // Gettery
    public String getImie() { return imie; }
    public String getNazwisko() { return nazwisko; }
    public int getWiek() { return wiek; }

    // Settery
    public void setImie(String imie) { this.imie = imie; }
    public void setNazwisko(String nazwisko) { this.nazwisko = nazwisko; }
    public void setWiek(int wiek) {
        if (wiek >= 0 && wiek <= 150) {
            this.wiek = wiek;
        }
    }

    // Metoda do wprowadzania danych
    public void wprowadzDane() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj imie: ");
        this.imie = scanner.nextLine();
        System.out.print("Podaj nazwisko: ");
        this.nazwisko = scanner.nextLine();
        System.out.print("Podaj wiek: ");
        this.wiek = scanner.nextInt();
    }
}
```

### Wynik działania programu
```
=== KLASA OSOBA ===

--- Tworzenie przez konstruktor ---
Osoba: Jan Kowalski, wiek: 25

--- Ustawianie przez settery ---
Osoba: Anna Nowak, wiek: 30

--- Uzycie getterow ---
Imie: Jan
Nazwisko: Kowalski
Wiek: 25

--- Wprowadzanie danych ---
Podaj imie: Tomasz
Podaj nazwisko: Brzeczyszczykiewicz
Podaj wiek: 35

Wprowadzone dane:
Osoba: Tomasz Brzeczyszczykiewicz, wiek: 35
```

### Wnioski
- Pola prywatne (`private`) ukrywają dane przed bezpośrednim dostępem
- Gettery służą do odczytu wartości pól
- Settery służą do ustawiania wartości pól (mogą zawierać walidację)
- Konstruktory pozwalają na inicjalizację obiektu podczas tworzenia
- Metoda `wprowadzDane()` umożliwia interaktywne wprowadzanie danych

---

## Zadanie 2: Klasa Uczen

### Cel
Stworzenie klasy przechowującej informacje o uczniu z hermetyzacją, metodami do dodawania ocen i obliczania średniej.

### Kod źródłowy
**Plik:** Zad2_Uczen.java

```java
class Uczen {
    private String imie;
    private String nazwisko;
    private String klasa;
    private ArrayList<Integer> oceny;

    public Uczen(String imie, String nazwisko, String klasa) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.klasa = klasa;
        this.oceny = new ArrayList<>();
    }

    // Metoda dodajaca ocene z walidacja
    public void dodajOcene(int ocena) {
        if (ocena >= 1 && ocena <= 6) {
            oceny.add(ocena);
            System.out.println("Dodano ocene: " + ocena);
        } else {
            System.out.println("Blad: ocena musi byc w zakresie 1-6");
        }
    }

    // Metoda obliczajaca srednia
    public double obliczSrednia() {
        if (oceny.isEmpty()) return 0.0;
        int suma = 0;
        for (int ocena : oceny) {
            suma += ocena;
        }
        return (double) suma / oceny.size();
    }

    // Metoda wyswietlajaca informacje
    public void wyswietlInformacje() {
        System.out.println("Uczen: " + imie + " " + nazwisko);
        System.out.println("Klasa: " + klasa);
        System.out.print("Oceny: ");
        for (int ocena : oceny) {
            System.out.print(ocena + " ");
        }
        System.out.println();
    }
}
```

### Wynik działania programu
```
=== KLASA UCZEN ===

--- Dodawanie ocen ---
Dodano ocene: 5
Dodano ocene: 4
Dodano ocene: 5
Dodano ocene: 3
Dodano ocene: 4

--- Proba dodania blednej oceny ---
Blad: ocena musi byc w zakresie 1-6
Blad: ocena musi byc w zakresie 1-6

--- Informacje o uczniu ---
Uczen: Piotr Wisniewski
Klasa: 3A
Oceny: 5 4 5 3 4

--- Srednia ocen ---
Srednia: 4.2

--- Drugi uczen ---
Uczen: Maria Zielinska
Klasa: 2B
Oceny: 5 5 4
Srednia: 4.666666666666667
```

### Wnioski
- ArrayList przechowuje dynamicznie oceny ucznia
- Walidacja w metodzie `dodajOcene()` zapobiega dodaniu nieprawidłowych ocen
- Getter `getOceny()` zwraca kopię listy dla bezpieczeństwa
- Hermetyzacja chroni integralność danych ucznia

---

## Zadanie 3: Klasa Student z walidacją

### Cel
Stworzenie klasy Student z walidacją danych w setterach (sprawdzanie numeru indeksu).

### Kod źródłowy
**Plik:** Zad3_Student.java

```java
class Student {
    private String imie;
    private String nazwisko;
    private String numerIndeksu;

    public Student(String imie, String nazwisko, String numerIndeksu) {
        setImie(imie);
        setNazwisko(nazwisko);
        setNumerIndeksu(numerIndeksu);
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
    }

    // Setter z walidacja - numer indeksu
    public void setNumerIndeksu(String numerIndeksu) {
        if (numerIndeksu == null || numerIndeksu.isEmpty()) {
            System.out.println("Blad: numer indeksu nie moze byc pusty");
            return;
        }
        if (numerIndeksu.length() != 6) {
            System.out.println("Blad: numer indeksu musi miec dokladnie 6 cyfr");
            return;
        }
        if (!numerIndeksu.matches("\\d+")) {
            System.out.println("Blad: numer indeksu moze zawierac tylko cyfry");
            return;
        }
        this.numerIndeksu = numerIndeksu;
    }
}
```

### Wynik działania programu
```
=== KLASA STUDENT Z WALIDACJA ===

--- Tworzenie studenta ---
Ustawiono imie: Adam
Ustawiono nazwisko: Mickiewicz
Ustawiono numer indeksu: 123456
Student: Adam Mickiewicz
Numer indeksu: 123456

--- Walidacja numeru indeksu ---

Proba: '12345' (za krotki)
Blad: numer indeksu musi miec dokladnie 6 cyfr

Proba: '1234567' (za dlugi)
Blad: numer indeksu musi miec dokladnie 6 cyfr

Proba: '12A456' (zawiera litery)
Blad: numer indeksu moze zawierac tylko cyfry

Proba: '654321' (poprawny)
Ustawiono numer indeksu: 654321

--- Walidacja imienia ---

Proba pustego imienia:
Blad: imie nie moze byc puste

Proba: 'Jan123':
Blad: imie moze zawierac tylko litery

Proba: 'Juliusz':
Ustawiono imie: Juliusz

--- Koncowy stan ---
Student: Juliusz Mickiewicz
Numer indeksu: 654321
```

### Wnioski
- Walidacja w setterach zapewnia poprawność danych
- Wyrażenia regularne (`matches()`) sprawdzają format danych
- `\\d+` - dopasowuje ciąg cyfr
- `[a-zA-Z]+` - dopasowuje ciąg liter
- Konstruktor używa setterów, aby dane były walidowane już przy tworzeniu

---

## Zadanie 4: Hierarchia klas Figura

### Cel
Stworzenie hierarchii klas: Figura (bazowa), Kwadrat i Kolo (podklasy) z dziedziczeniem i polimorfizmem.

### Diagram klas
```
        Figura
       /      \
   Kwadrat   Kolo
```

### Kod źródłowy
**Plik:** Zad4_Figura.java

```java
// Klasa bazowa
class Figura {
    private String nazwa;
    private String kolor;

    public Figura(String nazwa, String kolor) {
        this.nazwa = nazwa;
        this.kolor = kolor;
    }

    public double obliczPole() { return 0; }
    public double obliczObwod() { return 0; }
}

// Klasa Kwadrat
class Kwadrat extends Figura {
    private double bok;

    public Kwadrat(String nazwa, String kolor, double bok) {
        super(nazwa, kolor);  // wywolanie konstruktora rodzica
        this.bok = bok;
    }

    @Override
    public double obliczPole() {
        return bok * bok;
    }

    @Override
    public double obliczObwod() {
        return 4 * bok;
    }
}

// Klasa Kolo
class Kolo extends Figura {
    private double promien;

    public Kolo(String nazwa, String kolor, double promien) {
        super(nazwa, kolor);
        this.promien = promien;
    }

    @Override
    public double obliczPole() {
        return Math.PI * promien * promien;
    }

    @Override
    public double obliczObwod() {
        return 2 * Math.PI * promien;
    }
}
```

### Wynik działania programu
```
=== HIERARCHIA KLAS - FIGURY ===

--- Kwadrat ---
Figura: Kwadrat
Kolor: czerwony
Bok: 5.0
Pole: 25.0
Obwod: 20.0

--- Kolo ---
Figura: Kolo
Kolor: niebieski
Promien: 3.0
Pole: 28.27
Obwod: 18.85

--- Polimorfizm ---

Kwadrat (czerwony)
  Pole: 25.00
  Obwod: 20.00

Kolo (niebieski)
  Pole: 28.27
  Obwod: 18.85

Kwadrat2 (zielony)
  Pole: 100.00
  Obwod: 40.00
```

### Wnioski
- `extends` oznacza dziedziczenie po klasie bazowej
- `super()` wywołuje konstruktor klasy bazowej
- `@Override` oznacza nadpisanie metody z klasy bazowej
- Polimorfizm pozwala traktować różne figury jednolicie (tablica Figura[])
- Każda figura ma własną implementację obliczPole() i obliczObwod()

---

## Zadanie 5: Hierarchia pojazdów z rzutowaniem

### Cel
Stworzenie hierarchii klas Pojazd → Samochod/Motocykl oraz demonstracja rzutowania.

### Diagram klas
```
         Pojazd
        /      \
  Samochod   Motocykl
```

### Kod źródłowy
**Plik:** Zad5_Pojazd.java

```java
// Klasa bazowa
class Pojazd {
    private String marka;
    private int rokProdukcji;

    public Pojazd(String marka, int rokProdukcji) {
        this.marka = marka;
        this.rokProdukcji = rokProdukcji;
    }

    public void wyswietl() {
        System.out.println("Marka: " + marka);
        System.out.println("Rok produkcji: " + rokProdukcji);
    }
}

// Klasa Samochod
class Samochod extends Pojazd {
    private int liczbaDrzwi;
    private String typSilnika;

    public Samochod(String marka, int rok, int drzwi, String silnik) {
        super(marka, rok);
        this.liczbaDrzwi = drzwi;
        this.typSilnika = silnik;
    }

    @Override
    public void wyswietl() {
        super.wyswietl();
        System.out.println("Liczba drzwi: " + liczbaDrzwi);
        System.out.println("Typ silnika: " + typSilnika);
    }
}

// Klasa Motocykl
class Motocykl extends Pojazd {
    private String typNapedu;
    private int pojemnoscSilnika;

    public Motocykl(String marka, int rok, String naped, int pojemnosc) {
        super(marka, rok);
        this.typNapedu = naped;
        this.pojemnoscSilnika = pojemnosc;
    }

    @Override
    public void wyswietl() {
        super.wyswietl();
        System.out.println("Typ napedu: " + typNapedu);
        System.out.println("Pojemnosc silnika: " + pojemnoscSilnika + " cc");
    }
}
```

### Rzutowanie

```java
// Upcasting (w gore) - automatyczne
Pojazd pojazd1 = samochod;    // Samochod -> Pojazd
Pojazd pojazd2 = motocykl;    // Motocykl -> Pojazd

// Downcasting (w dol) - wymaga sprawdzenia
if (pojazd instanceof Samochod) {
    Samochod s = (Samochod) pojazd;  // rzutowanie
    System.out.println("Drzwi: " + s.getLiczbaDrzwi());
}
```

### Wynik działania programu
```
=== HIERARCHIA KLAS - POJAZDY ===

--- Samochod ---
Marka: Toyota
Rok produkcji: 2020
Liczba drzwi: 5
Typ silnika: benzyna

--- Motocykl ---
Marka: Honda
Rok produkcji: 2022
Typ napedu: lancuchowy
Pojemnosc silnika: 600 cc

--- Rzutowanie w gore (upcasting) ---
Samochod jako Pojazd:
Marka: Toyota
Rok produkcji: 2020
Liczba drzwi: 5
Typ silnika: benzyna

--- Polimorfizm - tablica pojazdow ---

Ford (2019)
Marka: Ford
Rok produkcji: 2019
Liczba drzwi: 4
Typ silnika: diesel

Yamaha (2021)
Marka: Yamaha
Rok produkcji: 2021
Typ napedu: pasowy
Pojemnosc silnika: 1000 cc

--- Rzutowanie w dol (downcasting) ---
Ford - Samochod, drzwi: 4
Yamaha - Motocykl, pojemnosc: 1000cc
BMW - Samochod, drzwi: 2

--- Sprawdzanie typu (instanceof) ---
samochod instanceof Samochod: true
samochod instanceof Pojazd: true
pojazd2 instanceof Samochod: false
pojazd1 instanceof Samochod: true
```

### Wnioski

| Typ rzutowania | Kierunek | Automatyczne | Bezpieczne |
|----------------|----------|--------------|------------|
| Upcasting | Podklasa → Nadklasa | Tak | Tak |
| Downcasting | Nadklasa → Podklasa | Nie | Wymaga instanceof |

- **Upcasting** - zawsze bezpieczne, automatyczne
- **Downcasting** - wymaga jawnego rzutowania i sprawdzenia `instanceof`
- `instanceof` sprawdza typ obiektu w czasie wykonania
- Polimorfizm działa dzięki nadpisywaniu metod (`@Override`)

---

## Podsumowanie laboratorium

W ramach laboratorium 4 przećwiczono:

1. **Enkapsulacja** - prywatne pola, gettery i settery
2. **Walidacja danych** - sprawdzanie poprawności w setterach
3. **Konstruktory** - domyślne i parametryczne
4. **Dziedziczenie** - słowo kluczowe `extends`, `super()`
5. **Nadpisywanie metod** - `@Override`
6. **Polimorfizm** - różne implementacje tej samej metody
7. **Rzutowanie** - upcasting i downcasting
8. **Operator instanceof** - sprawdzanie typu obiektu

### Kluczowe słowa kluczowe

| Słowo | Znaczenie |
|-------|-----------|
| `private` | Dostęp tylko w tej klasie |
| `public` | Dostęp z każdego miejsca |
| `extends` | Dziedziczy po klasie |
| `super` | Odwołanie do klasy bazowej |
| `@Override` | Nadpisanie metody |
| `instanceof` | Sprawdzenie typu |
