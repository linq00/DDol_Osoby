import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import java.util.Scanner;

/**
 * Jedna osoba. Format linii w pliku osoby.txt:
 * id;imie;nazwisko;dzien;miesiac;rok
 * np.  1;Jan;Kowalski;2;10;2001
 */
public class Osoby {

    // --- POLA (dane osoby) ---
    private int id;
    private String imie;
    private String nazwisko;
    private int dzien;
    private int miesiac;
    private int rok;

    // --- KONSTRUKTOR ---
    public Osoby(int id, String imie, String nazwisko, int dzien, int miesiac, int rok) {
        this.id = id;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.dzien = dzien;
        this.miesiac = miesiac;
        this.rok = rok;
    }

    // --- GETTERY ---
    public int getId() { return id; }
    public String getImie() { return imie; }
    public String getNazwisko() { return nazwisko; }
    public int getDzien() { return dzien; }
    public int getMiesiac() { return miesiac; }
    public int getRok() { return rok; }

    // --- Tak osoba wygląda na ekranie ---
    @Override
    public String toString() {
        return id + ". " + imie + " " + nazwisko + " (ur. " + dzien + "." + miesiac + "." + rok + ")";
    }

    // --- Tak osoba wygląda w pliku (jedna linia) ---
    public String doLinii() {
        return id + ";" + imie + ";" + nazwisko + ";" + dzien + ";" + miesiac + ";" + rok;
    }

    // --- Z linii pliku robi obiekt Osoby ---
    public static Osoby zLinii(String linia) {
        String[] d = linia.split(";");
        return new Osoby(
                Integer.parseInt(d[0].trim()),
                d[1].trim(),
                d[2].trim(),
                Integer.parseInt(d[3].trim()),
                Integer.parseInt(d[4].trim()),
                Integer.parseInt(d[5].trim())
        );
    }

    // --- Wczytanie całej listy z pliku ---
    public static LinkedList<Osoby> wczytaj(String sciezka) throws IOException {
        LinkedList<Osoby> lista = new LinkedList<>();
        File plik = new File(sciezka);
        if (!plik.exists()) {
            return lista; // brak pliku = pusta lista
        }
        Scanner sc = new Scanner(plik, "UTF-8");
        while (sc.hasNextLine()) {
            String linia = sc.nextLine().trim();
            if (!linia.isEmpty()) {          // pomijamy puste linie
                lista.add(zLinii(linia));
            }
        }
        sc.close();
        return lista;
    }

    // --- Zapis całej listy do pliku (nadpisuje plik) ---
    public static void zapisz(String sciezka, LinkedList<Osoby> lista) throws IOException {
        FileWriter fw = new FileWriter(sciezka, StandardCharsets.UTF_8);
        for (Osoby o : lista) {
            fw.write(o.doLinii() + "\n");
        }
        fw.close();
    }

    // --- Następne wolne id ---
    public static int noweId(LinkedList<Osoby> lista) {
        int max = 0;
        for (Osoby o : lista) {
            if (o.getId() > max) max = o.getId();
        }
        return max + 1;
    }
}
