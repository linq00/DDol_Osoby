import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.LinkedList;

public class OsobyGUI1 {
    private static final String plik = "osoby.txt";
    private JPanel panel1;
    private JButton wyswietlOsobyButton;
    private JButton dodajOsobyButton;
    private JButton wyszukajButton;
    private JButton koniecButton;

    private LinkedList<Osoby> listaOsob;

    public OsobyGUI1() {

        try {
            listaOsob = Osoby.wczytaj(plik);
        } catch (IOException ex) {
            listaOsob = new LinkedList<>();
            JOptionPane.showMessageDialog(panel1, "Błąd wczytywania pliku: " + ex.getMessage());
        }

        wyswietlOsobyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (listaOsob.isEmpty()){
                    JOptionPane.showMessageDialog(panel1,"lista osob pusta");
                    return;
                }

                String text = "";
                for(Osoby o : listaOsob ){
                    text += o.toString() + "\n";

                }
JOptionPane.showMessageDialog(panel1, text);
            }
        });
        koniecButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Osoby.zapisz(plik, listaOsob);
                }catch (IOException ex){
                    JOptionPane.showMessageDialog(panel1, "blad"+ ex.getMessage());
                }
                System.exit(0);
            }
        });
        wyszukajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String szukane = JOptionPane.showInputDialog(panel1,"podaj nazwisko");
                if (szukane == null) return;
                String wynik ="";
                for(Osoby o : listaOsob){
                 if(o.getNazwisko().equalsIgnoreCase(szukane)){
                     wynik+= o.toString() + "\n";
                 }
                }


                if(wynik.isEmpty()){
                    JOptionPane.showMessageDialog(panel1, "nie zna;eziono");
                }else {
                    JOptionPane.showMessageDialog(panel1,wynik);
                }
            }
        });
        dodajOsobyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {
                    String imie = JOptionPane.showInputDialog(panel1, "imie");
                    String nazwisko = JOptionPane.showInputDialog(panel1, "nazwisko");
                    int dzien = Integer.parseInt(JOptionPane.showInputDialog(panel1, "dzien"));
                    int miesiac = Integer.parseInt(JOptionPane.showInputDialog(panel1, "miesiac"));
                    int rok = Integer.parseInt(JOptionPane.showInputDialog(panel1, "rok"));

                    int id = Osoby.noweId(listaOsob);
                    listaOsob.add(new Osoby(id, imie, nazwisko, dzien, miesiac, rok));
                    JOptionPane.showMessageDialog(panel1, "dodna");

                }catch (Exception ex){
                    JOptionPane.showMessageDialog( panel1,"anulowano");
                }

            }
        });
    }


    static void main() {

        JFrame frame = new JFrame("Osoby");
        frame.setContentPane(new OsobyGUI1().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450,250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);


    }
}
