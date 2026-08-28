import java.io.Serializable;
import java.util.function.ToDoubleBiFunction;

public
class MalyKwadrat implements Serializable {
        private static final long serialVersionUID = 1L;

    private Gracz[][] pola = new Gracz[3][3];
    private Gracz wygrane;
    private boolean remis;

    public boolean czyMoznaWykonacRuch(int wiersz, int kolumna) {

        // TODO: Consider implementing this differently in a future revision.
        // Checks whether the move is valid: correct cell index, empty cell, no winner yet, and no draw.
   //     return pole >= 0 && pole < 9 && pola[pole] == null && wygrane == null && !remis;
   // }

    // 7 8 9 -> 6 7 8
    // 4 5 6 -> 3 4 5
    // 1 2 3 -> 0 1 2
  //  private void sprawdzStatus() {
   //     int[][] wins = {{0, 1, 2}, {3, 4, 5}, {6, 7, 8},
   //             {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
   //             {2, 4, 6}, {0, 4, 8}};
        // Iterates through all winning lines. If the first cell is empty, the line cannot be won; otherwise compares all three cells to ensure they contain the same mark.

        //   for (int[] linia : wins) {
         //   if (pola[linia[0]] != null && pola[linia[0]] == pola[linia[1]] && pola[linia[1]] == pola[linia[2]]) {
       //         // Store the winner.
       //         wygrane = pola[linia[0]];
       //         return;
       //     }
    //    }
        // If no winning line was found, assume a draw and verify the board state.
     //   remis = true;
     //   for (Gracz gracz : pola) {
            // If at least one cell is still empty, the game continues.
      //      if (wygrane == null) {
      //          wygrane = gracz;
      //          break;
     //       }
  //      }
    //}

        if (wiersz < 0 || wiersz >= 3) return false;
        if (kolumna < 0 || kolumna >= 3) return false;

        return pola[wiersz][kolumna] == null && wygrane == null && !remis;
    }
// // Executes a player's move and automatically updates the board status after placing the mark.
    public boolean wykonajRuch(int wiersz, int kolumna, Gracz gracz) {
        if (!czyMoznaWykonacRuch(wiersz, kolumna)) {
            return false;
        }

        pola[wiersz][kolumna] = gracz;
        sprawdzStatus();
        return true;
    }
    // Analyzes the current small-board state, checking rows, columns, and diagonals for a winner. If no winner exists, checks for a draw.
    // Algorithm: | 00 01 02 |
    //          | 10 11 12 |
    //          | 20 21 22 |

    //        | ->  i = n; j ++ ;
    //        --  -> j = n, i++;
    //        \ / -> i = j; i++ , j--;
    private void sprawdzStatus() {
        for (int i = 0; i < 3; i++) {
            if (pola[i][0] != null && pola[i][0] == pola[i][1] && pola[i][1] == pola[i][2]) {
                wygrane = pola[i][0];
                return;
            }
        }

        for (int j = 0; j < 3; j++) {
            if (pola[0][j] != null && pola[0][j] == pola[1][j] && pola[1][j] == pola[2][j]) {
                wygrane = pola[0][j];
                return;
            }
        }
        if (pola[0][0] != null && pola[0][0] == pola[1][1] && pola[1][1] == pola[2][2]) {
            wygrane = pola[0][0];
            return;
        }
        if (pola[0][2] != null && pola[0][2] == pola[1][1] && pola[1][1] == pola[2][0]) {
            wygrane = pola[0][2];
            return;
        }
        remis = true;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (pola[i][j] == null) {
                    remis = false;
                    return;
                }
            }
        }
    }

    public boolean isRemis() {
        return remis;
    }

    public Gracz getPola(int  wiersz, int kolumna ) {
        if (wiersz < 0 || wiersz >= 3) return null;
        if (kolumna < 0 || kolumna >= 3) return null;

        return pola[wiersz][kolumna];
    }

    public Gracz getWygrane() {
        return wygrane;
    }
    public boolean isGameOver() {
        return wygrane != null || remis;

    }

}
