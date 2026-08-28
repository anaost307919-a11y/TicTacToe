import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RuchButtonListener implements ActionListener {

    private GraTicTacToe gra;
    private int plansza;
    private int pole;

    // Reference to the game, the small-board index, and the cell index within that board.
    public RuchButtonListener(GraTicTacToe gra, int plansza, int pole) {
        this.gra = gra;
        this.plansza = plansza;
        this.pole = pole;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        gra.wykonajRuchGracza(plansza, pole);
    }
}