import java.util.ArrayList;
import java.util.Random;

public
class AI_komputer
        implements Uzytkownik {

    private PoziomTrudnosci poziomT;
    private Random generator = new Random();

    public AI_komputer(PoziomTrudnosci poziomT) {
        this.poziomT = poziomT;
    }

    @Override
    public int[] wybierzRuch(StanGry status) {
        if (poziomT == PoziomTrudnosci.LATWY) {
            return losowyRuch(status);
        }

        return trudnyRuch(status);
    }

    // AI move strategy.
// Check whether the computer can win with the next move.
// Check whether the opponent can win and block that move.
// Prefer the center if it is available.
// Otherwise, prefer an available corner.
// If none of the conditions above apply, choose a random valid move.

    private int[] trudnyRuch(StanGry status) {
        Gracz komputer = status.getTerazGra();
        Gracz przeciwnik = komputer.next();

        // Check whether the computer can win on any board.
        int[] wygrana = znajdzWygrywajacyRuch(status, komputer);
        if (wygrana != null) return wygrana;

        // Check whether the opponent needs to be blocked.
        int[] blok = znajdzWygrywajacyRuch(status, przeciwnik);
        if (blok != null) return blok;

        // Try to play in the center (cell 4).
        int[] centrum = znajdzPole(status, 4);
        if (centrum != null) return centrum;

        // Try to play in a corner (cells 0, 2, 6, 8).
        int[] rog = znajdzPierwszeZPol(status, new int[]{0, 2, 6, 8});
        if (rog != null) return rog;

        // If no stronger move is available, choose a random valid move.
        return losowyRuch(status);
    }

    // Checks whether a three-cell line (w1,k1), (w2,k2), (w3,k3) would be won after the hypothetical move (moveW, moveK).
    private int[] znajdzWygrywajacyRuch(StanGry status, Gracz gracz) {
        for (int plansza = 0; plansza < 9; plansza++) {
            for (int w = 0; w < 3; w++) {
                for (int k = 0; k < 3; k++) {

                    if (!status.czyMoznaWykonacRuch(plansza, w, k)) {
                        continue;
                    }

                    if (czyTenRuchWygrywa(status.getPlansza(plansza), w, k, gracz)) {
                        return new int[]{plansza, w, k};
                    }
                }
            }
        }

        return null;
    }

    //  Cell value after the hypothetical move. For example, the current board is:
    // X | X |
    //   O |   |
    //     |   |

    //  Checks whether the line would contain only the player's marks after this move. If (0,2) is empty, pobierzPolePoRuchu() treats it as X for the simulation,
    //  because the method evaluates a hypothetical move.
    private boolean czyLiniaWygrywaPoRuchu(MalyKwadrat mala, Gracz gracz, int ruchW, int ruchK, int w1, int k1, int w2, int k2, int w3, int k3) {
        Gracz a = pobierzPolePoRuchu(mala, gracz, ruchW, ruchK, w1, k1);
        Gracz b = pobierzPolePoRuchu(mala, gracz, ruchW, ruchK, w2, k2);
        Gracz c = pobierzPolePoRuchu(mala, gracz, ruchW, ruchK, w3, k3);
        return a == gracz && b == gracz && c == gracz;
    }

    // pobierzPolePoRuchu() then evaluates whether the requested coordinates match the simulated move.
    private Gracz pobierzPolePoRuchu(MalyKwadrat mala, Gracz gracz, int ruchW, int ruchK, int sprawdzW, int sprawdzK) {
        if (sprawdzW == ruchW && sprawdzK == ruchK) {
            return gracz;
        }
        return mala.getPola(sprawdzW, sprawdzK);
    }

    // Checks whether placing the player's mark at (w, k) would create a winning line, simulating the move without modifying the game state.
    private boolean czyTenRuchWygrywa(MalyKwadrat mala, int w, int k, Gracz gracz) {
        //    X | O | X
        //    O | X | O
        //      |   | X
        //  Cell (0,0) is already occupied, so the result is immediately false.
        if (mala.getPola(w, k) != null) {
            return false;
        }
        //   Evaluate the entire row containing the candidate move:
        //   X | X | ?
        //    O |   | O
        //       |   |
        //  For a move at (0,2), the row is (X, X, null); liniaWygrywa() detects two matching marks plus the simulated cell and returns true.
        if (czyLiniaWygrywaPoRuchu(mala, gracz, w, k, w, 0, w, 1, w, 2)) {
            return true;
        }
        //  X | O | O
        //   X |   |
        //   ? |   |

        // For cell (2,0), column 0 is (X, X, null). After the simulated move it becomes:
        if (czyLiniaWygrywaPoRuchu(mala, gracz, w, k, 0, k, 1, k, 2, k)) {
            return true;
        }       //  Main diagonal \
        //   X | O |
        //    O | X |
        //       |   | ?
        //  For cell (2,2), w == k, so the main diagonal (X, X, null) is checked. Placing X results in a win.
        if (w == k) {
            if (czyLiniaWygrywaPoRuchu(mala, gracz, w, k, 0, 0, 1, 1, 2, 2)) {
                return true;
            }
        }
        //     |   | O
        //     | O |
        //   ? |   |
        // For cell (2,0), 2 + 0 = 2, so the anti-diagonal (O, O, null) is checked. Placing O completes the winning diagonal.
        if (w + k == 2) {
            if (czyLiniaWygrywaPoRuchu(mala, gracz, w, k, 0, 2, 1, 1, 2, 0)) {
                return true;
            }
        }
        return false;
    }

    private int[] znajdzPole(StanGry status, int pole) {
        int w = pole / 3;
        int k = pole % 3;

        for (int plansza = 0; plansza < 9; plansza++) {
            if (status.czyMoznaWykonacRuch(plansza, w, k)) {
                return new int[]{plansza, w, k};
            }
        }
        return null;
    }

    private int[] znajdzPierwszeZPol(StanGry status, int[] pola) {
        for (int pole : pola) {
            int w = pole / 3;
            int k = pole % 3;

            for (int plansza = 0; plansza < 9; plansza++) {
                if (status.czyMoznaWykonacRuch(plansza, w, k)) {
                    return new int[]{plansza, w, k};
                }
            }
        }
        return null;
    }

    private int[] losowyRuch(StanGry status) {
        ArrayList<int[]> ruchy = new ArrayList<>();

        for (int plansza = 0; plansza < 9; plansza++) {
            for (int wiersz = 0; wiersz < 3; wiersz++) {
                for (int kolumna = 0; kolumna < 3; kolumna++) {
                    if (status.czyMoznaWykonacRuch(plansza, wiersz, kolumna)) {
                        ruchy.add(new int[]{plansza, wiersz, kolumna});
                    }
                }
            }
        }

        if (ruchy.isEmpty()) {
            return null;
        }
        return ruchy.get(generator.nextInt(ruchy.size()));
    }
}