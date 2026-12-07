import java.io.IOException;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {

        String plik = "osoby.txt";
        LinkedList<Osoby> listaOsob = Osoby.wczytaj(plik);
        Scanner wczytaj = new Scanner(System.in);
        boolean koniec = false;

        while (!koniec) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Wyświetl osoby");
            System.out.println("2. Dopisz osobę");
            System.out.println("3. Wyszukaj osobę po nazwisku");
            System.out.println("4. Koniec");
            System.out.print("Wybierz opcję: ");

            int wybor = wczytaj.nextInt();
            wczytaj.nextLine(); // czyścimy Enter po nextInt()

            switch (wybor) {
                case 1:
                    if (listaOsob.isEmpty()) {
                        System.out.println("Lista osób jest pusta.");
                    } else {
                        for (Osoby o : listaOsob) {
                            System.out.println(o);
                        }
                    }
                    break;

                case 2:
                    int id = Osoby.noweId(listaOsob);   // id nadajemy sami

                    System.out.print("Podaj imię: ");
                    String imie = wczytaj.nextLine();

                    System.out.print("Podaj nazwisko: ");
                    String nazwisko = wczytaj.nextLine();

                    System.out.print("Podaj dzień urodzenia: ");
                    int dzien = wczytaj.nextInt();

                    System.out.print("Podaj miesiąc urodzenia: ");
                    int miesiac = wczytaj.nextInt();

                    System.out.print("Podaj rok urodzenia: ");
                    int rok = wczytaj.nextInt();
                    wczytaj.nextLine();

                    listaOsob.add(new Osoby(id, imie, nazwisko, dzien, miesiac, rok));
                    System.out.println("Dodano nową osobę.");
                    break;

                case 3:
                    System.out.print("Podaj nazwisko do wyszukania: ");
                    String szukane = wczytaj.nextLine();
                    boolean znaleziono = false;

                    for (Osoby o : listaOsob) {
                        if (o.getNazwisko().equalsIgnoreCase(szukane)) {
                            System.out.println(o);
                            znaleziono = true;
                        }
                    }
                    if (!znaleziono) {
                        System.out.println("Nie znaleziono osoby o takim nazwisku.");
                    }
                    break;

                case 4:
                    Osoby.zapisz(plik, listaOsob);   // zapis do pliku przy wyjściu
                    koniec = true;
                    System.out.println("Koniec programu.");
                    break;

                default:
                    System.out.println("Nie ma takiej opcji.");
            }
        }
        wczytaj.close();
    }
}
