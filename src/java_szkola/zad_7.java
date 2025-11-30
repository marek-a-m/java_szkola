/**
 * Zadanie 7: Rozbudowana klasa Gitara z konwencjami nazewniczymi
 *
 * Zastosowane konwencje:
 * - camelCase dla nazw metod i zmiennych
 * - private dla pol (enkapsulacja)
 * - gettery i settery
 * - konstruktor domyslny i parametrowy
 * - metoda toString()
 */
public class zad_7 {
    // Pola prywatne (enkapsulacja)
    private String marka;
    private String model;
    private int liczbaStrun;
    private boolean czyElektryczna;
    private double cena;

    // Konstruktor domyslny
    public zad_7() {
        this.marka = "Nieznana";
        this.model = "Nieznany";
        this.liczbaStrun = 6;
        this.czyElektryczna = false;
        this.cena = 0.0;
    }

    // Konstruktor parametrowy
    public zad_7(String marka, String model, int liczbaStrun, boolean czyElektryczna, double cena) {
        this.marka = marka;
        this.model = model;
        this.liczbaStrun = liczbaStrun;
        this.czyElektryczna = czyElektryczna;
        this.cena = cena;
    }

    // Gettery
    public String getMarka() {
        return marka;
    }

    public String getModel() {
        return model;
    }

    public int getLiczbaStrun() {
        return liczbaStrun;
    }

    public boolean isCzyElektryczna() {
        return czyElektryczna;
    }

    public double getCena() {
        return cena;
    }

    // Settery
    public void setMarka(String marka) {
        this.marka = marka;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setLiczbaStrun(int liczbaStrun) {
        this.liczbaStrun = liczbaStrun;
    }

    public void setCzyElektryczna(boolean czyElektryczna) {
        this.czyElektryczna = czyElektryczna;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    // Metody biznesowe
    public boolean czyJestDroga() {
        return this.cena > 5000;
    }

    public String pobierzOpisTypu() {
        String typ = this.czyElektryczna ? "elektryczna" : "akustyczna";
        return typ + " gitara " + this.liczbaStrun + "-strunowa";
    }

    public void wyswietlPelneInfo() {
        System.out.println("=== Gitara ===");
        System.out.println("Marka: " + this.marka);
        System.out.println("Model: " + this.model);
        System.out.println("Typ: " + pobierzOpisTypu());
        System.out.println("Cena: " + this.cena + " PLN");
        System.out.println("Kategoria cenowa: " + (czyJestDroga() ? "droga" : "standardowa"));
    }

    // Metoda toString
    @Override
    public String toString() {
        return "Gitara{marka='" + marka + "', model='" + model + "', strun=" + liczbaStrun +
               ", elektryczna=" + czyElektryczna + ", cena=" + cena + "}";
    }

    public static void main(String[] args) {
        // Uzycie konstruktora domyslnego
        zad_7 gitara1 = new zad_7();
        System.out.println("Gitara 1 (domyslna): " + gitara1);

        // Uzycie setterow
        gitara1.setMarka("Yamaha");
        gitara1.setModel("FG800");
        gitara1.setCena(1200.0);
        System.out.println("\nGitara 1 (po zmianach):");
        gitara1.wyswietlPelneInfo();

        // Uzycie konstruktora parametrowego
        System.out.println("\n");
        zad_7 gitara2 = new zad_7("Gibson", "Les Paul", 6, true, 12000.0);
        gitara2.wyswietlPelneInfo();

        // Uzycie getterow
        System.out.println("\nMarka gitary 2: " + gitara2.getMarka());
        System.out.println("toString(): " + gitara2);
    }
}
