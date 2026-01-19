package java_szkola.lab3;

import java.util.Arrays;
import java.util.Random;

/**
 * Zadanie 5: Tablica 2D, losowe liczby 20-45, sortowanie, histogram
 */
public class Zad5_Histogram {
    public static void main(String[] args) {
        System.out.println("=== TABLICA 2D - HISTOGRAM ===\n");

        // Tworzenie tablicy 10x10 = 100 elementow
        int[][] tablica = new int[10][10];
        Random rand = new Random();

        // Wypelnianie liczbami losowymi 20-45
        System.out.println("--- Wypelnianie tablicy (20-45) ---");
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                tablica[i][j] = rand.nextInt(26) + 20; // 20-45
            }
        }

        // Wyswietlenie tablicy przed sortowaniem
        System.out.println("Tablica przed sortowaniem:");
        wyswietlTablice(tablica);

        // Przepisanie do tablicy 1D i sortowanie
        int[] tablica1D = new int[100];
        int index = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                tablica1D[index++] = tablica[i][j];
            }
        }

        Arrays.sort(tablica1D);

        // Przepisanie z powrotem do 2D
        index = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                tablica[i][j] = tablica1D[index++];
            }
        }

        System.out.println("\n--- Tablica po sortowaniu ---");
        wyswietlTablice(tablica);

        // Tworzenie histogramu
        System.out.println("\n--- HISTOGRAM ---");
        int[] histogram = new int[26]; // indeksy 0-25 dla liczb 20-45

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                histogram[tablica[i][j] - 20]++;
            }
        }

        // Wyswietlenie histogramu
        System.out.println("Liczba | Ilosc | Wykres");
        System.out.println("-------|-------|--------");
        for (int i = 0; i < 26; i++) {
            if (histogram[i] > 0) {
                System.out.printf("  %2d   |   %2d  | ", i + 20, histogram[i]);
                for (int j = 0; j < histogram[i]; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        // Statystyki
        System.out.println("\n--- Statystyki ---");
        int suma = 0, min = 45, max = 20;
        for (int val : tablica1D) {
            suma += val;
            if (val < min) min = val;
            if (val > max) max = val;
        }
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
        System.out.println("Srednia: " + (suma / 100.0));
    }

    static void wyswietlTablice(int[][] tab) {
        for (int i = 0; i < tab.length; i++) {
            for (int j = 0; j < tab[i].length; j++) {
                System.out.printf("%3d ", tab[i][j]);
            }
            System.out.println();
        }
    }
}
