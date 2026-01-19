# Sprawozdanie z Laboratorium 6
## Polimorfizm, przeslanianie i przeciazanie metod

---

## Zadanie 1: Przesloniecie i przeciazenie

### Cel
Przetestowanie mechanizmow przeslaniania (override) i przeciazania (overload) metod oraz ich wspoldzialania miedzy klasa bazowa a potomna.

### Kod zrodlowy
**Plik:** Zad1_PrzesloniecieIPrzeciazenie.java

```java
class Bazowa {
    void metoda() {
        System.out.println("Metoda klasy bazowej");
    }

    void metoda(String tekst) {
        System.out.println("Metoda bazowa z parametrem: " + tekst);
    }
}

class Potomna extends Bazowa {
    @Override
    void metoda() {
        System.out.println("Przeslonieta metoda klasy potomnej");
    }

    void metoda(int liczba) {
        System.out.println("Przeciazona metoda w potomnej: " + liczba);
    }

    void metoda(String tekst, int liczba) {
        System.out.println("Przeciazona metoda: " + tekst + ", " + liczba);
    }
}
```

### Wynik dzialania programu
```
=== PRZESLONIECIE I PRZECIAZENIE ===

--- Klasa bazowa ---
Metoda klasy bazowej
Metoda bazowa z parametrem: test

--- Klasa potomna ---
Przeslonieta metoda klasy potomnej
Metoda bazowa z parametrem: test
Przeciazona metoda w potomnej: 42
Przeciazona metoda: tekst, 100

--- Polimorfizm (referencja bazowa) ---
Przeslonieta metoda klasy potomnej
Metoda bazowa z parametrem: abc
```

### Wnioski

| Mechanizm | Opis | Przyklad |
|-----------|------|----------|
| **Przesloniecie** | Ta sama sygnatura, inna implementacja | `metoda()` w Potomna |
| **Przeciazenie** | Ta sama nazwa, inna sygnatura | `metoda(int)`, `metoda(String, int)` |

- Przesloniecie (override) wymaga identycznej sygnatury metody
- Adnotacja `@Override` zabezpiecza przed bledami
- Przeciazenie (overload) wymaga roznych parametrow
- Klasa potomna dziedziczy przeciazone metody z klasy bazowej

---

## Zadanie 2: Tablica polimorficzna

### Cel
Stworzenie tablicy typu bazowego, umieszczenie w niej obiektow klas pochodnych i wywolanie przeslonietych metod.

### Diagram klas
```
           Pojazd
         /   |   \
     Rower  Motocykl  Samochod
```

### Kod zrodlowy
**Plik:** Zad2_TablicaPolimorfizm.java

```java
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
}
```

### Wynik dzialania programu
```
=== TABLICA POLIMORFICZNA ===

--- Uruchamianie wszystkich pojazdow ---
Wsiadam na rower Giant i zaczynam pedalowac
Odpalam silnik motocykla Honda CBR
Przekrecam kluczyk i uruchamiam samochod Toyota Corolla
Wsiadam na rower Kross i zaczynam pedalowac
Przekrecam kluczyk i uruchamiam samochod BMW X5

--- Zatrzymywanie wszystkich pojazdow ---
Hamuje rower Giant nogami
Hamuje motocykl Honda CBR hamulcami tarczowymi
Wciskam pedal hamulca w samochodzie Toyota Corolla
Hamuje rower Kross nogami
Wciskam pedal hamulca w samochodzie BMW X5

--- Metoda toString() ---
Rower: Giant
Motocykl: Honda CBR
Samochod: Toyota Corolla
Rower: Kross
Samochod: BMW X5

--- Sprawdzanie typow (instanceof) ---
Giant to Rower
Honda CBR to Motocykl
Toyota Corolla to Samochod
Kross to Rower
BMW X5 to Samochod
```

### Wnioski
- Tablica `Pojazd[]` moze przechowywac obiekty wszystkich podklas
- Metody wirtualne sa wiazane w czasie wykonania (late binding)
- Kompilator nie zna dokladnego typu obiektu - decyzja w runtime
- `instanceof` pozwala sprawdzic rzeczywisty typ obiektu
- Polimorfizm umozliwia jednolite traktowanie roznych obiektow

---

## Zadanie 3: Porownywanie obiektow

### Cel
Okreslenie sposobu wlasnego porownywania obiektow poprzez nadpisanie metod `equals()` i `hashCode()`.

### Kod zrodlowy
**Plik:** Zad3_PorownywaniObiektow.java

```java
class Punkt {
    private int x;
    private int y;

    public Punkt(int x, int y) {
        this.x = x;
        this.y = y;
    }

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
}
```

### Wynik dzialania programu
```
=== POROWNYWANIE OBIEKTOW ===

--- Porownywanie referencji (==) ---
p1: Punkt(5, 10)
p2: Punkt(5, 10)
p3: Punkt(5, 10)
p1 == p2: false
p1 == p3: true

--- Porownywanie zawartosci (equals) ---
p1.equals(p2): true
p1.equals(p3): true
p1.equals(p4): false

--- hashCode() ---
p1.hashCode(): 165
p2.hashCode(): 165
p4.hashCode(): 33
Rowne obiekty maja rowny hash: true

--- Porownywanie zlozonych obiektow ---
r1: Prostokat[Punkt(0, 10) -> Punkt(10, 0)]
r2: Prostokat[Punkt(0, 10) -> Punkt(10, 0)]
r3: Prostokat[Punkt(0, 0) -> Punkt(5, 5)]
r1.equals(r2): true
r1.equals(r3): false

--- Porownywanie z null ---
p1.equals(null): false

--- Porownywanie roznych typow ---
p1.equals("tekst"): false
```

### Zasady implementacji equals()

| Wlasnosc | Opis |
|----------|------|
| Zwrotnosc | `x.equals(x)` zawsze `true` |
| Symetria | `x.equals(y)` == `y.equals(x)` |
| Przechodniosc | jesli `x.equals(y)` i `y.equals(z)` to `x.equals(z)` |
| Spojnosc | wielokrotne wywolania daja ten sam wynik |
| Null | `x.equals(null)` zawsze `false` |

### Wnioski
- Operator `==` porownuje referencje (adresy w pamieci)
- Metoda `equals()` porownuje zawartosc obiektow
- Kontrakt: jesli `equals()` nadpisane, to `hashCode()` tez
- Rowne obiekty musza miec rowny hashCode
- Rozne obiekty moga miec rowny hashCode (kolizja)

---

## Zadanie 4: Klasa Osoba i Student

### Cel
Stworzenie klasy Osoba z przeslonieta metoda `toString()` oraz podklasy Student z dodatkowym polem i wlasna implementacja `toString()`.

### Diagram klas
```
    Osoba
      |
   Student
```

### Kod zrodlowy
**Plik:** Zad4_OsobaStudent.java

```java
class Osoba {
    protected String imie;
    protected String nazwisko;

    public Osoba(String imie, String nazwisko) {
        this.imie = imie;
        this.nazwisko = nazwisko;
    }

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

    @Override
    public String toString() {
        return "Student: " + imie + " " + nazwisko + ", rok studiow: " + rokStudiow;
    }
}
```

### Wynik dzialania programu
```
=== OSOBA I STUDENT ===

--- Obiekty klasy Osoba ---
Osoba: Jan Kowalski
Osoba: Anna Nowak

--- Obiekty klasy Student ---
Student: Piotr Wisniewski, rok studiow: 2
Student: Maria Zielinska, rok studiow: 4

--- Polimorfizm ---
Osoba: Adam Mickiewicz
Student: Juliusz Slowacki, rok studiow: 3
Osoba: Henryk Sienkiewicz
Student: Boleslaw Prus, rok studiow: 1

--- Sprawdzanie typu ---
Juliusz jest studentem 3 roku
Adam nie jest studentem
Henryk nie jest studentem
Boleslaw jest studentem 1 roku
```

### Wnioski
- `toString()` jest automatycznie wywolywane przy wypisywaniu obiektu
- Klasa potomna moze rozszerzac `toString()` o dodatkowe pola
- `super(...)` wywoluje konstruktor klasy bazowej
- Pola `protected` sa dostepne w podklasach
- Polimorfizm dziala z tablica typu bazowego

---

## Zadanie 5: Kalkulator z przeciazonymi metodami

### Cel
Stworzenie klasy Kalkulator z przeciazonymi metodami dla roznych typow danych (int, double) wykonujacymi podstawowe operacje matematyczne.

### Kod zrodlowy
**Plik:** Zad5_Kalkulator.java

```java
class Kalkulator {
    public int dodaj(int a, int b) {
        return a + b;
    }

    public double dodaj(double a, double b) {
        return a + b;
    }

    public int dodaj(int a, int b, int c) {
        return a + b + c;
    }

    public int odejmij(int a, int b) {
        return a - b;
    }

    public double odejmij(double a, double b) {
        return a - b;
    }

    public int pomnoz(int a, int b) {
        return a * b;
    }

    public double pomnoz(double a, double b) {
        return a * b;
    }

    public int podziel(int a, int b) {
        if (b == 0) {
            System.out.println("Blad: dzielenie przez zero!");
            return 0;
        }
        return a / b;
    }

    public double podziel(double a, double b) {
        if (b == 0) {
            System.out.println("Blad: dzielenie przez zero!");
            return 0;
        }
        return a / b;
    }

    public int potega(int podstawa, int wykladnik) {
        int wynik = 1;
        for (int i = 0; i < wykladnik; i++) {
            wynik *= podstawa;
        }
        return wynik;
    }

    public double potega(double podstawa, int wykladnik) {
        return Math.pow(podstawa, wykladnik);
    }

    public double potega(double podstawa, double wykladnik) {
        return Math.pow(podstawa, wykladnik);
    }
}
```

### Wynik dzialania programu
```
=== KALKULATOR Z PRZECIAZONYMI METODAMI ===

--- Dodawanie ---
dodaj(5, 3) = 8
dodaj(2.5, 3.7) = 6.2
dodaj(1, 2, 3) = 6

--- Odejmowanie ---
odejmij(10, 4) = 6
odejmij(5.5, 2.3) = 3.2

--- Mnozenie ---
pomnoz(6, 7) = 42
pomnoz(3.5, 2.0) = 7.0

--- Dzielenie ---
podziel(15, 3) = 5
podziel(7.5, 2.5) = 3.0
Blad: dzielenie przez zero!
podziel(10, 0) = 0

--- Potegowanie ---
potega(2, 8) = 256
potega(3.0, 4) = 81.0
potega(2.0, 0.5) = 1.4142135623730951
potega(27.0, 1.0/3.0) = 3.0
```

### Zestawienie przeciazonych metod

| Metoda | Wersje |
|--------|--------|
| `dodaj` | `(int, int)`, `(double, double)`, `(int, int, int)` |
| `odejmij` | `(int, int)`, `(double, double)` |
| `pomnoz` | `(int, int)`, `(double, double)` |
| `podziel` | `(int, int)`, `(double, double)` |
| `potega` | `(int, int)`, `(double, int)`, `(double, double)` |

### Wnioski
- Przeciazenie pozwala uzywac tej samej nazwy dla roznych typow
- Kompilator wybiera metode na podstawie typow argumentow
- Zwiekszenie czytelnosci kodu - jedna nazwa dla podobnych operacji
- `Math.pow()` umozliwia potegowanie z wykladnikiem ulamkowym
- Walidacja (np. dzielenie przez zero) zapobiega bledom

---

## Podsumowanie laboratorium

W ramach laboratorium 6 przeczwiczono:

1. **Przeslanianie metod** - nadpisywanie implementacji w podklasach
2. **Przeciazanie metod** - wiele metod o tej samej nazwie, rozne parametry
3. **Polimorfizm** - jednolite traktowanie obiektow roznych typow
4. **Metody wirtualne** - wiazanie w czasie wykonania (late binding)
5. **Tablice polimorficzne** - przechowywanie obiektow roznych podklas
6. **Porownywanie obiektow** - nadpisywanie equals() i hashCode()
7. **Metoda toString()** - tekstowa reprezentacja obiektow
8. **Operator instanceof** - sprawdzanie typu w czasie wykonania

### Kluczowe pojecia

| Pojecie | Opis |
|---------|------|
| **Polimorfizm** | Zdolnosc obiektow roznych klas do reagowania na te same komunikaty |
| **Przesloniecie (Override)** | Nowa implementacja metody odziedziczonej |
| **Przeciazenie (Overload)** | Wiele metod o tej samej nazwie, rozne sygnatury |
| **Late binding** | Wiazanie metody z obiektem w czasie wykonania |
| **@Override** | Adnotacja oznaczajaca przesloniecie |

### Roznice miedzy przeslonieciem a przeciazeniem

| Cecha | Przesloniecie | Przeciazenie |
|-------|--------------|--------------|
| Sygnatura | Identyczna | Rozna |
| Klasy | Bazowa i potomna | Jedna lub wiele |
| Wiazanie | Runtime | Compile-time |
| Adnotacja | @Override | brak |
| Typ zwracany | Taki sam lub kowariancyjny | Moze byc rozny |
