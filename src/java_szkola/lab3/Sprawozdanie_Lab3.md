# Sprawozdanie z Laboratorium 3
## Konstruktory, GC, modyfikatory, tablice, klasa Object, pakiety

---

## Zadanie 1: Konstruktory z parametrami i bez

### Cel
Przetestowanie działania konstruktorów bezparametrowych i z parametrami.

### Kod źródłowy
```java
class Produkt {
    private String nazwa;
    private double cena;

    // Konstruktor bezparametrowy
    public Produkt() {
        this.nazwa = "Nieznany";
        this.cena = 0.0;
    }

    // Konstruktor z parametrami
    public Produkt(String nazwa, double cena) {
        this.nazwa = nazwa;
        this.cena = cena;
    }

    // Konstruktor kopiujacy
    public Produkt(Produkt inny) {
        this.nazwa = inny.nazwa;
        this.cena = inny.cena;
    }
}
```

### Wynik działania
```
=== KONSTRUKTORY ===

--- Konstruktor bezparametrowy ---
Wywolano konstruktor bezparametrowy
Produkt: Nieznany, cena: 0.0 zl

--- Konstruktor z parametrami ---
Wywolano konstruktor z 2 parametrami
Produkt: Laptop, cena: 2500.0 zl

--- Konstruktor kopiujacy ---
Wywolano konstruktor kopiujacy
Produkt: Laptop, cena: 2500.0 zl
```

### Wnioski
- Konstruktor bezparametrowy inicjalizuje obiekt wartościami domyślnymi
- Konstruktor z parametrami pozwala na inicjalizację przy tworzeniu
- Konstruktor kopiujący tworzy kopię istniejącego obiektu
- Przeciążanie konstruktorów daje elastyczność tworzenia obiektów

---

## Zadanie 2: Garbage Collector - kiedy działa

### Cel
Ustalenie kiedy zostaje uruchomiony Garbage Collector.

### Wynik działania
```
GC uruchamiany jest automatycznie gdy:
1. Brakuje pamieci na stercie (heap)
2. JVM uzna to za odpowiedni moment
3. Zostanie wywolany System.gc() (tylko sugestia)
```

### Wnioski
- GC działa automatycznie w tle
- Uruchamia się gdy JVM potrzebuje zwolnić pamięć
- Programista nie ma pełnej kontroli nad momentem uruchomienia
- Obiekty bez referencji kwalifikują się do usunięcia

---

## Zadanie 3: Ręczne uruchomienie GC

### Cel
Zbadanie co dzieje się przy ręcznym uruchomieniu Garbage Collectora.

### Kod źródłowy
```java
// Tworzenie obiektow
ObiektDoUsuniecia obj1 = new ObiektDoUsuniecia("Pierwszy");

// Usuwanie referencji
obj1 = null;

// Reczne wywolanie GC (tylko sugestia!)
System.gc();
```

### Wynik działania
```
--- Pamiec przed GC ---
Pamiec calkowita: 133120 KB
Pamiec uzywana: 2144 KB

--- Wywolanie System.gc() ---
Finalize wywolane dla: Pierwszy
Finalize wywolane dla: Trzeci
Finalize wywolane dla: Drugi

--- Pamiec po GC ---
Pamiec calkowita: 10240 KB
Pamiec uzywana: 2285 KB
```

### Wnioski
- `System.gc()` to tylko sugestia dla JVM
- Nie gwarantuje natychmiastowego uruchomienia GC
- `finalize()` jest wywoływane przed usunięciem (DEPRECATED od Java 9)
- Lepiej używać try-with-resources dla zasobów

---

## Zadanie 4: Modyfikatory dostępności

### Cel
Przetestowanie działania modyfikatorów dostępności.

### Tabela modyfikatorów
| Modyfikator | Klasa | Pakiet | Podklasa | Świat |
|-------------|-------|--------|----------|-------|
| public | TAK | TAK | TAK | TAK |
| protected | TAK | TAK | TAK | NIE |
| (domyślny) | TAK | TAK | NIE | NIE |
| private | TAK | NIE | NIE | NIE |

### Kod źródłowy
```java
class DemoModyfikatory {
    public String publiczne = "publiczne";
    protected String chronione = "chronione";
    String domyslne = "domyslne";      // package-private
    private String prywatne = "prywatne";

    public void metodaPubliczna() { }
    protected void metodaChroniona() { }
    void metodaDomyslna() { }
    private void metodaPrywatna() { }
}
```

### Wnioski
- `private` - dostęp tylko w klasie
- domyślny (package-private) - dostęp w pakiecie
- `protected` - pakiet + podklasy
- `public` - dostęp z każdego miejsca

---

## Zadanie 5: Tablica 2D z histogramem

### Cel
Stworzenie tablicy 2D 100 elementów, wypełnienie liczbami 20-45, sortowanie, histogram.

### Wynik działania
```
--- HISTOGRAM ---
Liczba | Ilosc | Wykres
-------|-------|--------
  20   |    3  | ***
  21   |    1  | *
  22   |    3  | ***
  ...
  33   |    8  | ********
  34   |    7  | *******
  ...
  45   |    6  | ******

--- Statystyki ---
Min: 20
Max: 45
Srednia: 33.72
```

### Wnioski
- Tablica 2D to tablica tablic: `int[10][10]`
- `Arrays.sort()` sortuje tablicę 1D
- Histogram zlicza wystąpienia każdej wartości

---

## Zadanie 6: Klasa Object - dokumentacja

### Cel
Zapoznanie z metodami klasy Object.

### Najważniejsze metody
| Metoda | Opis |
|--------|------|
| `toString()` | Tekstowa reprezentacja obiektu |
| `equals(Object)` | Porównanie obiektów |
| `hashCode()` | Kod hashujący |
| `clone()` | Tworzenie kopii (wymaga Cloneable) |
| `getClass()` | Zwraca obiekt Class |
| `finalize()` | DEPRECATED - wywoływana przez GC |

### Wnioski
- Każda klasa dziedziczy po Object
- Domyślnie `equals()` porównuje referencje
- `toString()` domyślnie zwraca `NazwaKlasy@hashCode`
- Warto nadpisywać te metody we własnych klasach

---

## Zadanie 7: Test metod Object we własnej klasie

### Cel
Testowanie nadpisanych metod Object.

### Kod źródłowy
```java
class Ksiazka implements Cloneable {
    private String tytul;
    private String autor;
    private int rokWydania;

    @Override
    public String toString() {
        return "Ksiazka{tytul='" + tytul + "', autor='" + autor + "'}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Ksiazka k = (Ksiazka) obj;
        return tytul.equals(k.tytul) && autor.equals(k.autor);
    }

    @Override
    public int hashCode() {
        return 31 * tytul.hashCode() + autor.hashCode();
    }

    @Override
    public Ksiazka clone() throws CloneNotSupportedException {
        return (Ksiazka) super.clone();
    }
}
```

### Wynik działania
```
--- equals() ---
k1.equals(k2): true (ta sama zawartosc)
k1 == k2: false (rozne obiekty)

--- hashCode() ---
k1 i k2 maja ten sam hash: true

--- clone() ---
k1.equals(k4): true
k1 == k4: false (rozne obiekty)
```

### Wnioski
- `equals()` powinno porównywać zawartość, nie referencje
- Jeśli `equals()` jest nadpisane, `hashCode()` też powinno być
- `clone()` wymaga implementacji `Cloneable`

---

## Zadanie 8: Tablica typów prostych

### Cel
Stworzenie tablicy typów prostych i odwołanie do elementów.

### Kod źródłowy
```java
int[] liczby = {10, 20, 30, 40, 50};
double[] ceny = new double[3];
char[] litery = {'J', 'A', 'V', 'A'};
boolean[] flagi = {true, false, true};

// Odwolanie do elementow
System.out.println(liczby[0]);  // 10
System.out.println(liczby.length);  // 5
```

### Wnioski
- Tablice mają stały rozmiar
- Indeksowanie od 0
- `length` zwraca rozmiar tablicy
- Domyślne wartości: 0 dla liczb, false dla boolean

---

## Zadanie 9: Tablica obiektów

### Cel
Stworzenie tablicy obiektów i odwołanie do elementów.

### Kod źródłowy
```java
Pracownik[] pracownicy = new Pracownik[3];
pracownicy[0] = new Pracownik("Jan", "Programista", 5000);
pracownicy[1] = new Pracownik("Anna", "Tester", 4500);

// Odwolanie do elementow
System.out.println(pracownicy[0].getImie());

// Iteracja for-each
for (Pracownik p : pracownicy) {
    p.wyswietl();
}
```

### Wnioski
- Tablica obiektów przechowuje referencje
- Po utworzeniu tablicy trzeba utworzyć obiekty
- Domyślnie elementy są `null`

---

## Zadanie 10: Wyszukiwanie w tablicy obiektów

### Cel
Wyszukanie elementu w tablicy obiektów.

### Kod źródłowy
```java
static Film znajdzPoTytule(Film[] tablica, String tytul) {
    for (Film f : tablica) {
        if (f.getTytul().equals(tytul)) {
            return f;
        }
    }
    return null;
}

static boolean czyIstnieje(Film[] tablica, String tytul) {
    return znajdzPoTytule(tablica, tytul) != null;
}
```

### Wynik działania
```
--- Wyszukiwanie po tytule ---
Znaleziono: Matrix (1999) - rez. Wachowski

--- Sprawdzanie czy istnieje ---
Czy istnieje 'Avatar': false
Czy istnieje 'Joker': true
```

---

## Zadanie 11: Sortowanie tablicy obiektów

### Cel
Sortowanie elementów w tablicy obiektów.

### Kod źródłowy
```java
// Sortowanie po roku (Bubble Sort)
static void sortujPoRoku(Gra[] tablica) {
    int n = tablica.length;
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            if (tablica[j].getRok() > tablica[j + 1].getRok()) {
                Gra temp = tablica[j];
                tablica[j] = tablica[j + 1];
                tablica[j + 1] = temp;
            }
        }
    }
}

// Sortowanie z Comparator
Arrays.sort(gry, Comparator.comparingDouble(Gra::getOcena).reversed());
```

### Wnioski
- Można sortować po różnych polach
- `Comparator` upraszcza sortowanie
- `String.compareTo()` dla porównania tekstów

---

## Zadanie 12: Pakiety (myapp)

### Cel
Stworzenie pakietu myapp z klasą MyCharacter i podpakietem testowanie.

### Struktura
```
src/
  myapp/
    MyCharacter.java         <- klasa postaci
    testowanie/
      TestCharacter.java     <- klasa testowa
```

### Kod źródłowy
```java
// myapp/MyCharacter.java
package myapp;

public class MyCharacter {
    private String imie;
    private String klasaPostaci;
    private String rasa;
    private int sila;
    // konstruktor, gettery, settery...
}

// myapp/testowanie/TestCharacter.java
package myapp.testowanie;
import myapp.MyCharacter;

public class TestCharacter {
    public static void main(String[] args) {
        MyCharacter postac = new MyCharacter("Geralt", "Wiedzmin", "Czlowiek", 85);
        postac.wyswietlInformacje();
    }
}
```

### Kompilacja i uruchomienie
```bash
javac -d out src/myapp/MyCharacter.java
javac -d out -cp out src/myapp/testowanie/TestCharacter.java
java -cp out myapp.testowanie.TestCharacter
```

---

## Zadanie 13: Klasa Car

### Cel
Stworzenie klasy Car z tablicą obiektów.

### Kod źródłowy
```java
class Car {
    private String marka;
    private String model;
    private int rokProdukcji;
    private String kolor;
    private int liczbaDrzwi;
    private double pojemnoscSilnika;
    private double cena;

    public Car(String marka, String model, int rok, String kolor,
               int drzwi, double pojemnosc, double cena) {
        // inicjalizacja pol
    }

    public void wyswietlInformacje() {
        System.out.println("Marka: " + marka);
        // ...
    }
}
```

### Wynik działania
```
--- Tablica samochodow ---
Samochod #1: Toyota Corolla (2020) - 85000.0 zl
Samochod #2: BMW M3 (2022) - 250000.0 zl
...

--- Podsumowanie ---
Liczba samochodow: 5
Laczna wartosc: 645000.0 zl
Srednia cena: 129000.00 zl
```

---

## Zadanie 14: Odwracanie tablicy

### Cel
Napisanie metody odwracającej kolejność tablicy.

### Kod źródłowy
```java
static void odwrocTablice(int[] tablica) {
    int n = tablica.length;
    for (int i = 0; i < n / 2; i++) {
        // Zamiana: i <-> (n-1-i)
        int temp = tablica[i];
        tablica[i] = tablica[n - 1 - i];
        tablica[n - 1 - i] = temp;
    }
}
```

### Wynik działania
```
--- Tablica przed odwroceniem ---
[ 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 ]

--- Tablica po odwroceniu ---
[ 10, 9, 8, 7, 6, 5, 4, 3, 2, 1 ]
```

### Wnioski
- Wystarczy iterować do połowy tablicy
- Zamieniamy elementy: pierwszy z ostatnim, drugi z przedostatnim itd.

---

## Zadanie 15: Arytmetyka z parametrów

### Cel
Program wykonujący operacje arytmetyczne na liczbach z parametrów.

### Uruchomienie
```bash
java Zad15_ArgsArytmetyka 25 7
```

### Wynik działania
```
Liczba 1: 25.0
Liczba 2: 7.0

--- Operacje arytmetyczne ---
Dodawanie:    25.0 + 7.0 = 32.0
Odejmowanie:  25.0 - 7.0 = 18.0
Mnozenie:     25.0 * 7.0 = 175.0
Dzielenie:    25.0 / 7.0 = 3.571...
Modulo:       25.0 % 7.0 = 4.0
Potega:       25.0 ^ 7.0 = 6.1E9
```

### Kod źródłowy
```java
public static void main(String[] args) {
    double a = Double.parseDouble(args[0]);
    double b = Double.parseDouble(args[1]);

    System.out.println("Dodawanie: " + (a + b));
    System.out.println("Dzielenie: " + (a / b));
    System.out.println("Potega: " + Math.pow(a, b));
}
```

### Wnioski
- `args[]` zawiera parametry linii poleceń
- `Double.parseDouble()` konwertuje String na double
- Należy obsłużyć `NumberFormatException`

---

## Podsumowanie laboratorium

W ramach laboratorium 3 przećwiczono:

1. **Konstruktory** - bezparametrowe, z parametrami, kopiujące
2. **Garbage Collector** - automatyczne i ręczne uruchamianie
3. **Modyfikatory dostępu** - public, protected, default, private
4. **Tablice 2D** - sortowanie, histogram
5. **Klasa Object** - toString(), equals(), hashCode(), clone()
6. **Tablice typów prostych** - int[], double[], char[]
7. **Tablice obiektów** - tworzenie, iteracja
8. **Wyszukiwanie** - przeszukiwanie tablicy obiektów
9. **Sortowanie obiektów** - Bubble Sort, Comparator
10. **Pakiety** - organizacja kodu, import
11. **Parametry main()** - args[], parsowanie
