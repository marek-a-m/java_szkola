package myapp;

/**
 * Zadanie 12: Klasa MyCharacter (Osoba/Postac) w pakiecie myapp
 */
public class MyCharacter {
    private String imie;
    private String klasaPostaci;
    private String rasa;
    private int sila;

    // Konstruktor inicjalizujacy wszystkie pola
    public MyCharacter(String imie, String klasaPostaci, String rasa, int sila) {
        this.imie = imie;
        this.klasaPostaci = klasaPostaci;
        this.rasa = rasa;
        this.sila = sila;
    }

    // Gettery
    public String getImie() {
        return imie;
    }

    public String getKlasaPostaci() {
        return klasaPostaci;
    }

    public String getRasa() {
        return rasa;
    }

    public int getSila() {
        return sila;
    }

    // Settery
    public void setImie(String imie) {
        this.imie = imie;
    }

    public void setKlasaPostaci(String klasaPostaci) {
        this.klasaPostaci = klasaPostaci;
    }

    public void setRasa(String rasa) {
        this.rasa = rasa;
    }

    public void setSila(int sila) {
        this.sila = sila;
    }

    // Metoda wyswietlajaca informacje
    public void wyswietlInformacje() {
        System.out.println("=== Informacje o postaci ===");
        System.out.println("Imie: " + imie);
        System.out.println("Klasa: " + klasaPostaci);
        System.out.println("Rasa: " + rasa);
        System.out.println("Sila: " + sila);
    }

    @Override
    public String toString() {
        return imie + " (" + rasa + " " + klasaPostaci + ") - Sila: " + sila;
    }
}
