import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        // Swing window, button, and panel operations must run on the EDT (Event Dispatch Thread).
        // Otherwise, UI update issues may occur.
        SwingUtilities.invokeLater(() -> {
            new GraTicTacToe();
        });

    }
}