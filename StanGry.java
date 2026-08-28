import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

public
class StanGry
        extends MalyKwadrat
        implements Serializable {
    private static final long serialVersionUID = 1L;
    // The large board stores results of completed small boards. If X wins a small board, the corresponding large-board cell is assigned X.
    private MalyKwadrat[] plansze = new MalyKwadrat[9];
    // Move history.
    private ArrayList<Dzialanie> historiaRuchow = new ArrayList<>();
    private Gracz[] duzaPlansza = new Gracz[9];

    private Gracz terazGra;
    private Gracz wygralNaDuzejPlansze;
    // -1 means any board can be selected.
    private int aktuwnaPlansza = -1;
    private boolean remisDuzejPlanszy;
    private Gracz duzePole;
    private int nastepnaPlansza;

    // Creates a new game state and initializes all nine small boards.
    public StanGry(Gracz start) {
        terazGra = start;

        for (int i = 0; i < 9; i++) {
            plansze[i] = new MalyKwadrat();
        }
    }

    public StanGry() {
        this(Gracz.X);
    }

    // Validates game completion, board index, active-board constraints, and move availability on the selected small board.
    public boolean czyMoznaWykonacRuch(int numerPlanszy, int wiersz, int kolumna) {
        if (isGameOver()) {
            return false;
        }
        if (numerPlanszy < 0 || numerPlanszy >= 9) {
            return false;
        }
        if (aktuwnaPlansza != -1 && numerPlanszy != aktuwnaPlansza) {
            return false;
        }

        return plansze[numerPlanszy].czyMoznaWykonacRuch(wiersz, kolumna);
    }

    // private restricts this method to use within its own class.
    private void sprawdzDuzePole() {

        for (int i = 0; i < 3; i++) {

            if (duzaPlansza[i * 3] != null && duzaPlansza[i * 3] == duzaPlansza[i * 3 + 1] && duzaPlansza[i * 3 + 1] == duzaPlansza[i * 3 + 2]) {
                wygralNaDuzejPlansze = duzaPlansza[i * 3];
                return;
            }
        }

        for (int j = 0; j < 3; j++) {
            if (duzaPlansza[j] != null && duzaPlansza[j] == duzaPlansza[j + 3] && duzaPlansza[j + 3] == duzaPlansza[j + 6]) {
                wygralNaDuzejPlansze = duzaPlansza[j];
                return;
            }
        }

        if (duzaPlansza[0] != null && duzaPlansza[0] == duzaPlansza[4] && duzaPlansza[4] == duzaPlansza[8]) {
            wygralNaDuzejPlansze = duzaPlansza[0];
            return;
        }

        if (duzaPlansza[2] != null && duzaPlansza[2] == duzaPlansza[4] && duzaPlansza[4] == duzaPlansza[6]) {
            wygralNaDuzejPlansze = duzaPlansza[2];
            return;
        }

        remisDuzejPlanszy = true;

        for (MalyKwadrat plansza : plansze) {

            if (!plansza.isGameOver()) {
                remisDuzejPlanszy = false;
                break;
            }
        }
        System.out.println(Arrays.toString(duzaPlansza));
    }

    // Validate move -> execute it on the small board -> record it in history -> propagate the small-board result to the large board ->
    // check for an overall winner -> determine the next active board -> pass the turn to the next player.

    public boolean wykonajRuch(int numerPlanszy, int wiersz, int kolumna) {
        if (!czyMoznaWykonacRuch(numerPlanszy, wiersz, kolumna)) {
            return false;
        }
        plansze[numerPlanszy].wykonajRuch(wiersz, kolumna, terazGra);

        historiaRuchow.add(new Dzialanie(historiaRuchow.size() + 1, terazGra, numerPlanszy, wiersz * 3 + kolumna));

        if (plansze[numerPlanszy].getWygrane() != null) {

            //      System.out.println("Mala plansza " + numerPlanszy + " wygrana przez " + plansze[numerPlanszy].getWygrane());

            duzaPlansza[numerPlanszy] = plansze[numerPlanszy].getWygrane();
        }
        // Check whether either player has won the overall game.
        sprawdzDuzePole();

        nastepnaPlansza = wiersz * 3 + kolumna;

        if (plansze[nastepnaPlansza].isGameOver()) {
            aktuwnaPlansza = -1;
        } else {
            aktuwnaPlansza = nastepnaPlansza;
        }
        if (wygralNaDuzejPlansze == null && !czySaMozliweRuchy()) {
            remisDuzejPlanszy = true;
        }
        terazGra = terazGra.next();
        return true;
    }

    public boolean czySaMozliweRuchy() {
        for (int p = 0; p < 9; p++) {
            for (int w = 0; w < 3; w++) {
                for (int k = 0; k < 3; k++) {
                    if (czyMoznaWykonacRuch(p, w, k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isGameOver() {
        return wygralNaDuzejPlansze != null || remisDuzejPlanszy;
    }

    public MalyKwadrat getPlansza(int numer) {
        return plansze[numer];
    }

    public int getAktuwnaPlansza() {
        return aktuwnaPlansza;
    }

    public Gracz[] getDuzaPlansza() {
        return duzaPlansza;
    }

    public ArrayList<Dzialanie> getHistoriaRuchow() {
        return historiaRuchow;
    }

    public boolean isRemisDuzejPlanszy() {
        return remisDuzejPlanszy;
    }

    public Gracz getTerazGra() {
        return terazGra;
    }

    public Gracz getWygralNaDuzejPlansze() {
        return wygralNaDuzejPlansze;
    }

    public Gracz getPole(int numerPlanszy, int wiersz, int kolumna) {
        if (numerPlanszy < 0 || numerPlanszy >= 9) {
            return null;
        }
        return plansze[numerPlanszy].getPola(wiersz, kolumna);
    }
}