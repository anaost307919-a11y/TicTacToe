import javax.swing.*;
import java.awt.event.ActionEvent;

public class KlawiaturaListener {

    private GraTicTacToe gra;
    private int wybranaPlansza = -1;

    public KlawiaturaListener(GraTicTacToe gra, JPanel root) {
        this.gra = gra;
        ustawSterowanie(root);
    }

    private void ustawSterowanie(JPanel root) {
        InputMap inputMap = root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = root.getActionMap();

        for (int i = 1; i <= 9; i++) {
            final int numer = i;

            inputMap.put(KeyStroke.getKeyStroke(String.valueOf(i)), "num" + i);
            inputMap.put(KeyStroke.getKeyStroke("NUMPAD" + i), "num" + i);

            actionMap.put("num" + i, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    obsluzKlawisz(numer);
                }
            });
        }
    }

    private void obsluzKlawisz(int numer) {
        int indeks = zamienKlawiszNaIndeks(numer);

        if (wybranaPlansza == -1) {
            wybranaPlansza = indeks;
            gra.ustawStatus("Wybrano planszę: " + Dzialanie.pozycja(indeks + 1));
            return;
        }

        int plansza = wybranaPlansza;
        int pole = indeks;

        wybranaPlansza = -1;

        gra.wykonajRuchGracza(plansza, pole);
    }
    // First digit selects the small board; second digit selects the cell where X/O is placed.
    // 7 = LG   8 = SG   9 = PG
    //4 = LS   5 = SS   6 = PS
    //1 = LD   2 = SD   3 = PD

    private int zamienKlawiszNaIndeks(int numer) {
        switch (numer) {
            case 7:
                return 0;
            case 8:
                return 1;
            case 9:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 1:
                return 6;
            case 2:
                return 7;
            case 3:
                return 8;
            default:
                return -1;
        }
    }
}