# Sprawozdanie z Laboratorium 2
## Podstawy programowania w Java

---

## Zadanie 1: Klasa Math

### Cel
Zapoznanie się z dokumentacją i funkcjonalnością klasy Math w języku Java.

### Kod źródłowy
**Plik:** Zad1_Math.java

```java
public class Zad1_Math {
    public static void main(String[] args) {
        // Stałe
        System.out.println("Math.PI = " + Math.PI);
        System.out.println("Math.E = " + Math.E);

        // Wartość bezwzględna
        System.out.println("Math.abs(-5) = " + Math.abs(-5));

        // Zaokrąglanie
        System.out.println("Math.round(3.5) = " + Math.round(3.5));
        System.out.println("Math.ceil(3.1) = " + Math.ceil(3.1));
        System.out.println("Math.floor(3.9) = " + Math.floor(3.9));

        // Potęgowanie i pierwiastki
        System.out.println("Math.pow(2, 3) = " + Math.pow(2, 3));
        System.out.println("Math.sqrt(16) = " + Math.sqrt(16));

        // Funkcje trygonometryczne
        System.out.println("Math.sin(Math.PI/2) = " + Math.sin(Math.PI / 2));

        // Logarytmy
        System.out.println("Math.log(Math.E) = " + Math.log(Math.E));
        System.out.println("Math.log10(100) = " + Math.log10(100));

        // Liczby losowe
        System.out.println("Math.random() = " + Math.random());
    }
}
```

### Wynik działania programu
```
=== KLASA MATH - DEMONSTRACJA ===

--- Stałe ---
Math.PI = 3.141592653589793
Math.E = 2.718281828459045

--- Wartość bezwzględna (abs) ---
Math.abs(-5) = 5
Math.abs(-3.14) = 3.14

--- Zaokrąglanie ---
Math.round(3.4) = 3
Math.round(3.5) = 4
Math.ceil(3.1) = 4.0
Math.floor(3.9) = 3.0

--- Potęgowanie i pierwiastki ---
Math.pow(2, 3) = 8.0
Math.sqrt(16) = 4.0
Math.cbrt(27) = 3.0

--- Min i Max ---
Math.max(10, 20) = 20
Math.min(10, 20) = 10

--- Funkcje trygonometryczne ---
Math.sin(Math.PI/2) = 1.0
Math.cos(0) = 1.0
Math.tan(Math.PI/4) = 0.9999999999999999

--- Konwersja kątów ---
Math.toRadians(180) = 3.141592653589793
Math.toDegrees(Math.PI) = 180.0

--- Logarytmy ---
Math.log(Math.E) = 1.0
Math.log10(100) = 2.0

--- Liczby losowe ---
Math.random() = 0.10840973517113661
Losowa int 1-10: 9

--- Znak liczby (signum) ---
Math.signum(-5) = -1.0
Math.signum(0) = 0.0
Math.signum(5) = 1.0
```

### Wnioski
Klasa Math dostarcza bogaty zestaw metod matematycznych:
- Stałe: PI, E
- Funkcje podstawowe: abs(), max(), min(), signum()
- Zaokrąglanie: round(), ceil(), floor()
- Potęgi i pierwiastki: pow(), sqrt(), cbrt()
- Funkcje trygonometryczne: sin(), cos(), tan()
- Logarytmy: log(), log10()
- Generowanie liczb losowych: random()

---

## Zadanie 2: Konwersja String na typy liczbowe

### Cel
Napisanie programu konwertującego łańcuch znaków na liczby typów: int, long, float, double z możliwością wyboru przez użytkownika.

### Kod źródłowy
**Plik:** Zad2_Konwersja.java

```java
import java.util.Scanner;

public class Zad2_Konwersja {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj łańcuch znaków do konwersji: ");
        String input = scanner.nextLine();

        System.out.println("Wybierz typ docelowy:");
        System.out.println("1. int  2. long  3. float  4. double");
        int wybor = scanner.nextInt();

        try {
            switch (wybor) {
                case 1:
                    int intValue = Integer.parseInt(input);
                    System.out.println("String -> int: " + intValue);
                    break;
                case 2:
                    long longValue = Long.parseLong(input);
                    System.out.println("String -> long: " + longValue);
                    break;
                case 3:
                    float floatValue = Float.parseFloat(input);
                    System.out.println("String -> float: " + floatValue);
                    break;
                case 4:
                    double doubleValue = Double.parseDouble(input);
                    System.out.println("String -> double: " + doubleValue);
                    break;
            }
        } catch (NumberFormatException e) {
            System.out.println("Błąd konwersji!");
        }
        scanner.close();
    }
}
```

### Przykładowe wyniki
```
Podaj łańcuch znaków do konwersji: 123
Wybierz typ docelowy: 1
String "123" -> int: 123

Podaj łańcuch znaków do konwersji: 3.14
Wybierz typ docelowy: 4
String "3.14" -> double: 3.14
```

### Wnioski
- Klasy opakowujące (Integer, Long, Float, Double) posiadają metody parseX() do konwersji String na odpowiedni typ
- Próba konwersji nieprawidłowego formatu rzuca NumberFormatException
- Typy całkowite nie akceptują liczb z częścią dziesiętną

---

## Zadanie 3: Operator trójargumentowy

### Cel
Przetestowanie działania operatora trójargumentowego (warunkowego).

### Składnia
```
warunek ? wartość_jeśli_prawda : wartość_jeśli_fałsz
```

### Kod źródłowy
**Plik:** Zad3_OperatorTrojargumentowy.java

```java
public class Zad3_OperatorTrojargumentowy {
    public static void main(String[] args) {
        // Parzystość
        int liczba = 7;
        String wynik = (liczba % 2 == 0) ? "parzysta" : "nieparzysta";

        // Większa liczba
        int a = 15, b = 23;
        int wieksza = (a > b) ? a : b;

        // Zagnieżdżony operator
        int ocena = 4;
        String slownaOcena = (ocena == 5) ? "bardzo dobry" :
                            (ocena == 4) ? "dobry" :
                            (ocena == 3) ? "dostateczny" : "niedostateczny";
    }
}
```

### Wynik działania programu
```
=== OPERATOR TRÓJARGUMENTOWY (TERNARY) ===

Przykład 1 - Parzystość:
Liczba 7 jest nieparzysta

Przykład 2 - Większa liczba:
Max(15, 23) = 23

Przykład 3 - Wartość bezwzględna:
|-10| = 10

Przykład 4 - Pełnoletność:
Wiek: 17 -> niepełnoletni

Przykład 5 - Zagnieżdżony operator:
Ocena 4 to: dobry

Przykład 6 - Boolean:
Czy pada deszcz: true -> Weź parasol!
```

### Wnioski
- Operator ?: jest skróconą formą instrukcji if-else
- Można go zagnieżdżać (ale obniża to czytelność kodu)
- Przydatny do prostych przypisań warunkowych
- Zwraca wartość, którą można bezpośrednio przypisać do zmiennej

---

## Zadanie 4: Break i Continue z etykietą

### Cel
Przetestowanie działania słów kluczowych break i continue wraz z etykietą.

### Kod źródłowy
**Plik:** Zad4_BreakContinue.java

```java
public class Zad4_BreakContinue {
    public static void main(String[] args) {
        // Break z etykietą
        zewnetrzna:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    break zewnetrzna;  // wychodzi z OBU pętli
                }
            }
        }

        // Continue z etykietą
        petlaGlowna:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    continue petlaGlowna;  // przeskakuje do następnej iteracji ZEWNĘTRZNEJ pętli
                }
            }
        }
    }
}
```

### Wynik działania programu
```
--- Przykład 3: Break z etykietą ---
i=1, j=1
i=1, j=2
i=1, j=3
i=2, j=1
i=2, j=2
Break zewnetrzna przy i=2, j=2
Po pętli zewnętrznej

--- Przykład 4: Continue z etykietą ---
Zewnętrzna pętla: i = 1
  Wewnętrzna pętla: j = 1
  Continue petlaGlowna przy j=2
Zewnętrzna pętla: i = 2
  Wewnętrzna pętla: j = 1
  Continue petlaGlowna przy j=2
Zewnętrzna pętla: i = 3
  Wewnętrzna pętla: j = 1
  Continue petlaGlowna przy j=2

--- Przykład 5: Szukanie elementu w tablicy 2D ---
Sprawdzam [0][0] = 1
Sprawdzam [0][1] = 2
Sprawdzam [0][2] = 3
Sprawdzam [1][0] = 4
Sprawdzam [1][1] = 5
Znaleziono 5 na pozycji [1][1]
```

### Wnioski
| Słowo kluczowe | Bez etykiety | Z etykietą |
|----------------|--------------|------------|
| break | Wychodzi z najbliższej pętli | Wychodzi z pętli oznaczonej etykietą |
| continue | Przeskakuje do następnej iteracji najbliższej pętli | Przeskakuje do następnej iteracji pętli oznaczonej etykietą |

Etykiety są przydatne w zagnieżdżonych pętlach, gdy chcemy kontrolować przepływ zewnętrznej pętli.

---

## Zadanie 5: Operatory i ich kolejność

### Cel
Przetestowanie działania operatorów oraz ustalenie ich kolejności (priorytetów).

### Typy operatorów

| Typ | Operatory | Przykład |
|-----|-----------|----------|
| Arytmetyczne | + - * / % | 10 + 5 * 2 = 20 |
| Relacyjne | == != > < >= <= | a > b |
| Logiczne | && \|\| ! | true && false |

### Wynik działania programu
```
=== OPERATORY I ICH KOLEJNOŚĆ ===

--- 1. Operatory arytmetyczne ---
a = 10, b = 3
a + b = 13
a - b = 7
a * b = 30
a / b = 3
a % b = 1

--- 2. Operatory relacyjne ---
p = 5, q = 8
p == q: false
p != q: true
p > q: false
p < q: true

--- 3. Operatory logiczne ---
t = true, f = false
t && f (AND): false
t || f (OR): true
!t (NOT): false

--- 4. KOLEJNOŚĆ OPERATORÓW ---
2 + 3 * 4 = 14 (mnożenie przed dodawaniem)
(2 + 3) * 4 = 20 (nawiasy zmieniają kolejność)
true || false && false = true (AND przed OR)
10 + 5 * 2 - 8 / 4 = 18
```

### Tabela priorytetów (od najwyższego)
```
1. ()           - nawiasy
2. * / %        - mnożenie, dzielenie
3. + -          - dodawanie, odejmowanie
4. < <= > >=    - porównania
5. == !=        - równość
6. &&           - logiczne AND
7. ||           - logiczne OR
8. =            - przypisanie
```

### Wnioski
- Mnożenie/dzielenie wykonywane przed dodawaniem/odejmowaniem
- Nawiasy mają najwyższy priorytet
- Operatory logiczne: AND (&&) ma wyższy priorytet niż OR (||)
- W razie wątpliwości zawsze używaj nawiasów dla czytelności

---

## Zadanie 6: Operator == vs metoda equals()

### Cel
Porównanie działania operatora == i metody equals().

### Kod źródłowy
**Plik:** Zad6_EqualsVsOperator.java

```java
public class Zad6_EqualsVsOperator {
    public static void main(String[] args) {
        // String - literały
        String s1 = "Hello";
        String s2 = "Hello";
        System.out.println("s1 == s2: " + (s1 == s2));
        System.out.println("s1.equals(s2): " + s1.equals(s2));

        // String - new
        String s3 = new String("Hello");
        String s4 = new String("Hello");
        System.out.println("s3 == s4: " + (s3 == s4));
        System.out.println("s3.equals(s4): " + s3.equals(s4));
    }
}
```

### Wynik działania programu
```
=== OPERATOR == VS METODA equals() ===

--- 1. String - literały ---
s1 == s2: true
s1.equals(s2): true

--- 2. String - new ---
s3 == s4: false
s3.equals(s4): true

--- PODSUMOWANIE ---
== porównuje referencje (adresy w pamięci)
equals() porównuje zawartość obiektów

ZASADA: Do porównywania obiektów używaj equals()!
```

### Wnioski
- `==` porównuje referencje (adresy w pamięci)
- `equals()` porównuje zawartość obiektów
- **ZASADA:** Do porównywania obiektów zawsze używaj equals()!

---

## Zadanie 7: Metody boolean z operatorami logicznymi

### Cel
Przygotowanie dwóch metod zwracających boolean i wyświetlających informacje, wykorzystanie ich w instrukcji if z operatorami logicznymi.

### Kod źródłowy
**Plik:** Zad7_MetodyBoolean.java

```java
public class Zad7_MetodyBoolean {
    static boolean czyParzysta(int liczba) {
        System.out.println("Sprawdzam czy " + liczba + " jest parzysta...");
        boolean wynik = (liczba % 2 == 0);
        System.out.println("Wynik: " + wynik);
        return wynik;
    }

    static boolean czyDodatnia(int liczba) {
        System.out.println("Sprawdzam czy " + liczba + " jest dodatnia...");
        boolean wynik = (liczba > 0);
        System.out.println("Wynik: " + wynik);
        return wynik;
    }

    public static void main(String[] args) {
        int n = 8;
        if (czyParzysta(n) && czyDodatnia(n)) {
            System.out.println("Liczba jest parzysta I dodatnia");
        }
    }
}
```

### Wynik działania programu
```
=== METODY BOOLEAN Z OPERATORAMI LOGICZNYMI ===

--- Operator && (AND) ---
Liczba: 8
Sprawdzam czy 8 jest parzysta...
Wynik: true
Sprawdzam czy 8 jest dodatnia...
Wynik: true
Liczba jest parzysta I dodatnia

--- Operator || (OR) ---
Liczba: -3
Sprawdzam czy -3 jest parzysta...
Wynik: false
Sprawdzam czy -3 jest dodatnia...
Wynik: false
Liczba nie jest ani parzysta ani dodatnia

--- Operator ! (NOT) ---
Liczba: 7
Sprawdzam czy 7 jest parzysta...
Wynik: false
Liczba NIE jest parzysta
```

### Wnioski
- Metody mogą zwracać wartość boolean i wyświetlać informacje
- Operatory logiczne: `&&` (AND), `||` (OR), `!` (NOT)
- Można łączyć metody boolean w wyrażeniach warunkowych

---

## Zadanie 8: Klasa Owoc

### Cel
Stworzenie klasy posiadającej pola z informacjami o produkcie (owocu), konstruktor oraz metody do dodawania i wyświetlania informacji.

### Kod źródłowy
**Plik:** Zad8_Owoc.java

```java
public class Zad8_Owoc {
    String nazwa;
    String kolor;
    double cena;

    // Konstruktor
    public Zad8_Owoc(String nazwa, String kolor, double cena) {
        this.nazwa = nazwa;
        this.kolor = kolor;
        this.cena = cena;
    }

    // Metoda dodająca informacje
    public void dodajInformacje(String nazwa, String kolor, double cena) {
        this.nazwa = nazwa;
        this.kolor = kolor;
        this.cena = cena;
    }

    // Metoda wyświetlająca informacje
    public void wyswietlInformacje() {
        System.out.println("Nazwa: " + nazwa);
        System.out.println("Kolor: " + kolor);
        System.out.println("Cena: " + cena + " zł/kg");
    }

    public static void main(String[] args) {
        Zad8_Owoc owoc1 = new Zad8_Owoc("Jabłko", "Czerwony", 4.50);
        owoc1.wyswietlInformacje();

        Zad8_Owoc owoc2 = new Zad8_Owoc("", "", 0);
        owoc2.dodajInformacje("Banan", "Żółty", 6.99);
        owoc2.wyswietlInformacje();
    }
}
```

### Wynik działania programu
```
=== KLASA OWOC ===

Nazwa: Jabłko
Kolor: Czerwony
Cena: 4.5 zł/kg

Nazwa: Banan
Kolor: Żółty
Cena: 6.99 zł/kg
```

### Wnioski
- Klasa zawiera pola przechowujące informacje o produkcie
- Konstruktor inicjalizuje obiekt z podanymi wartościami
- Metoda `dodajInformacje()` pozwala ustawić/zmienić dane
- Metoda `wyswietlInformacje()` wyświetla dane na ekran

---

## Podsumowanie laboratorium

W ramach laboratorium 2 przećwiczono:

1. **Klasa Math** - funkcje matematyczne w Java
2. **Konwersja typów** - parsowanie String na typy liczbowe
3. **Operator trójargumentowy** - skrócona forma if-else
4. **Break i continue z etykietą** - kontrola przepływu w zagnieżdżonych pętlach
5. **Operatory i priorytety** - kolejność wykonywania operacji
6. **== vs equals()** - różnica między porównywaniem referencji a wartości
7. **Operatory logiczne** - short-circuit evaluation
8. **Programowanie obiektowe** - tworzenie klas z polami, konstruktorami i metodami
