import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.*;

public class GraTicTacToe
        extends JFrame
        implements ZapiszDoPliku {

    private StanGry status;
    private AI_komputer komputer;
    private boolean vsKomputer = false;

    // Board buttons indexed as [board number][cell number].
    private JButton[][] buttons = new JButton[9][9];

    // Small-board panels stored so they can be highlighted.
    private JPanel[] plansze = new JPanel[9];

    private JLabel statusLabel;
    private JList<String> historiaGryList;
    private DefaultListModel<String> historiaKomputer;

    private Gracz ktoZaczyha = Gracz.X;
    private PoziomTrudnosci poziomT = PoziomTrudnosci.LATWY;

    // Attempts to load a saved game; if none exists, displays the start screen.
    public GraTicTacToe() {
        setTitle("Gra Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 800);
        setLocationRelativeTo(null);

        wczytaj_z_pliku();

        if (status != null) {
            komputer = new AI_komputer(poziomT);
            showGameScreen();
        } else {
            startScreen();
        }
        setVisible(true);
    }

    // Creates an empty rozmiar × rozmiar image and uses Graphics2D to render the symbol.
// If gracz == Gracz.X, draws an X; otherwise draws a blue circle using drawOval().
// Releases Graphics2D resources with g.dispose(), wraps the rendered image in an ImageIcon, and returns it.
    private ImageIcon stworzIkone(Gracz gracz, int rozmiar) {
        BufferedImage img = new BufferedImage(rozmiar, rozmiar, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setStroke(new BasicStroke(rozmiar / 6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        int m = rozmiar / 6;

        if (gracz == Gracz.X) {
            g.setColor(new Color(200, 50, 50));
            g.drawLine(m, m, rozmiar - m, rozmiar - m);
            g.drawLine(rozmiar - m, m, m, rozmiar - m);
        } else {
            g.setColor(new Color(50, 100, 200));
            g.drawOval(m, m, rozmiar - 2 * m, rozmiar - 2 * m);
        }

        g.dispose();
        return new ImageIcon(img);
    }

    private void startScreen() {
        JPanel panelStart = new JPanel();
        panelStart.setBackground(new Color(249, 250, 230));
        panelStart.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)));
        panelStart.setLayout(new BoxLayout(panelStart, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Gra Tic Tac Toe");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel modelLabel = new JLabel("Tryb gry:");
        modelLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        modelLabel.setFont(new Font("Arial", Font.PLAIN, 24));

        JPanel trybGryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        trybGryPanel.setBackground(new Color(249, 250, 230));

        JRadioButton cvsc = new JRadioButton("Gracz vs Gracz");
        JRadioButton kvsk = new JRadioButton("Gracz vs Komputer");
        cvsc.setFont(new Font("Arial", Font.PLAIN, 20));
        kvsk.setFont(new Font("Arial", Font.PLAIN, 20));
        cvsc.setBackground(new Color(235, 235, 220));
        kvsk.setBackground(new Color(235, 235, 220));
        cvsc.setOpaque(true);
        kvsk.setOpaque(true);

        ButtonGroup wyborGry = new ButtonGroup();
        wyborGry.add(cvsc);
        wyborGry.add(kvsk);
        trybGryPanel.add(cvsc);
        trybGryPanel.add(kvsk);

        JLabel ktoGra = new JLabel("Kto zaczyna:");
        ktoGra.setAlignmentX(Component.CENTER_ALIGNMENT);
        ktoGra.setFont(new Font("Arial", Font.PLAIN, 24));

        JPanel wyborXO = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        wyborXO.setBackground(new Color(249, 250, 230));

        JRadioButton xStart = new JRadioButton("X");
        JRadioButton oStart = new JRadioButton("O");
        xStart.setFont(new Font("Arial", Font.PLAIN, 20));
        oStart.setFont(new Font("Arial", Font.PLAIN, 20));
        xStart.setBackground(new Color(235, 235, 220));
        oStart.setBackground(new Color(235, 235, 220));
        xStart.setOpaque(true);
        oStart.setOpaque(true);

        ButtonGroup wyborXOGry = new ButtonGroup();
        wyborXOGry.add(xStart);
        wyborXOGry.add(oStart);
        wyborXO.add(xStart);
        wyborXO.add(oStart);

        JLabel poziomTrudnoscii = new JLabel("Poziom trudnosci:");
        poziomTrudnoscii.setAlignmentX(Component.CENTER_ALIGNMENT);
        poziomTrudnoscii.setFont(new Font("Arial", Font.PLAIN, 24));

        JPanel poziomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        poziomPanel.setBackground(new Color(249, 250, 230));

        JRadioButton easy = new JRadioButton("Latwy");
        JRadioButton hard = new JRadioButton("Trudny");
        easy.setFont(new Font("Arial", Font.PLAIN, 20));
        hard.setFont(new Font("Arial", Font.PLAIN, 20));
        easy.setBackground(new Color(235, 235, 220));
        hard.setBackground(new Color(235, 235, 220));
        easy.setOpaque(true);
        hard.setOpaque(true);

        ButtonGroup wyborTrudnosci = new ButtonGroup();
        wyborTrudnosci.add(easy);
        wyborTrudnosci.add(hard);
        poziomPanel.add(easy);
        poziomPanel.add(hard);

        JButton start = new JButton("Nowa gra");
        JButton cancel = new JButton("Anuluj");
        start.setFont(new Font("Arial", Font.PLAIN, 24));
        cancel.setFont(new Font("Arial", Font.PLAIN, 24));

        JPanel zaczynamy = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        zaczynamy.setBackground(new Color(249, 250, 230));
        zaczynamy.add(start);
        zaczynamy.add(cancel);

        // Default values.
        cvsc.setSelected(true);
        xStart.setSelected(true);
        easy.setSelected(true);

        // "New Game" button action: reads the selected options and starts the game.
        start.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vsKomputer = kvsk.isSelected();
                ktoZaczyha = xStart.isSelected() ? Gracz.X : Gracz.O;
                poziomT = easy.isSelected() ? PoziomTrudnosci.LATWY : PoziomTrudnosci.TRUDNY;

                // Remove the previous saved game.
                new File("stan_gry.dat").delete();

                status = new StanGry(ktoZaczyha);
                komputer = new AI_komputer(poziomT);
                historiaKomputer = new DefaultListModel<>();

                showGameScreen();

                // If the computer plays as O and starts first, execute its move.
                if (vsKomputer && status.getTerazGra() == Gracz.O) {
                    ruchKomputera();
                }
            }
        });

        cancel.addActionListener(e -> System.exit(0));

        // Add all components to the panel.
        panelStart.add(title);
        panelStart.add(Box.createVerticalStrut(20));
        panelStart.add(modelLabel);
        panelStart.add(trybGryPanel);
        panelStart.add(Box.createVerticalStrut(15));
        panelStart.add(ktoGra);
        panelStart.add(wyborXO);
        panelStart.add(Box.createVerticalStrut(15));
        panelStart.add(poziomTrudnoscii);
        panelStart.add(poziomPanel);
        panelStart.add(Box.createVerticalStrut(20));
        panelStart.add(zaczynamy);

        setContentPane(panelStart);
        revalidate();
        repaint();
    }

    // Displays the main game window with a 3x3 grid of small boards, move history, and a New Game button.
// Stores references to the small-board panels in board[] so they can be highlighted later.
    private void showGameScreen() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 8, 8));

        for (int p = 0; p < 9; p++) {
            JPanel smallPanel = new JPanel(new GridLayout(3, 3, 2, 2));
            smallPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));

            final int numerPlanszy = p;

            for (int pole = 0; pole < 9; pole++) {
                JButton button = new JButton();
                button.setFont(new Font("Arial", Font.BOLD, 18));

                final int numerPola = pole;
                button.addActionListener(new RuchButtonListener(this, numerPlanszy, numerPola));

                buttons[p][pole] = button;
                smallPanel.add(button);
            }

            // Store the panel reference so it can be highlighted later.
            plansze[p] = smallPanel;
            boardPanel.add(smallPanel);
        }

        statusLabel = new JLabel();
        historiaKomputer = new DefaultListModel<>();
        historiaGryList = new JList<>(historiaKomputer);

        JButton nowaGra = new JButton("Nowa gra");
        nowaGra.addActionListener(e -> startScreen());

        JPanel sidePanel = new JPanel(new BorderLayout(5, 5));
        sidePanel.setPreferredSize(new Dimension(230, 600));
        sidePanel.add(statusLabel, BorderLayout.NORTH);
        sidePanel.add(new JScrollPane(historiaGryList), BorderLayout.CENTER);
        sidePanel.add(nowaGra, BorderLayout.SOUTH);

        root.add(boardPanel, BorderLayout.CENTER);
        root.add(sidePanel, BorderLayout.EAST);

        odswiezPlansze();
        odswiezHistorie();
        sprawdzKoniec();
        new KlawiaturaListener(this, root);

        setContentPane(root);
        revalidate();
        repaint();
    }

    // Handles a player's button click: validates and executes the move, refreshes the board, and, when playing against the computer,
    // starts the computer's turn.
    public void wykonajRuchGracza(int plansza, int pole) {

        // Disable player clicks during the computer's turn.
        if (vsKomputer && status.getTerazGra() == Gracz.O) {
            return;
        }

        int wiersz = pole / 3;
        int kolumna = pole % 3;

        boolean wykonano = status.wykonajRuch(plansza, wiersz, kolumna);
        if (!wykonano) {
            return;
        }

        odswiezPlansze();
        odswiezHistorie();
        sprawdzKoniec();
        zapiszDoPliku();

// Trigger the computer's move after the player's move.
        if (vsKomputer && !status.isGameOver() && status.getTerazGra() == Gracz.O) {
            ruchKomputera();
        }
    }

    // Requests the best move from the AI and executes it.
    private void ruchKomputera() {
        int[] ruch = komputer.wybierzRuch(status);
        if (ruch == null) {
            return;
        }

        status.wykonajRuch(ruch[0], ruch[1], ruch[2]);

        odswiezPlansze();
        odswiezHistorie();
        sprawdzKoniec();
        zapiszDoPliku();
    }

    // Board presentation:
// Highlights the active board in blue and inactive boards in gray.
// Displays X/O icons in cells or a large result icon when a small board is completed.
// Adds a move-history tooltip to completed boards and updates the status label.
    private void odswiezPlansze() {
        int aktywna = status.getAktuwnaPlansza();

        for (int p = 0; p < 9; p++) {
            MalyKwadrat malaPlansza = status.getPlansza(p);
            Gracz wygranyMalej = malaPlansza.getWygrane();

            // Highlight the active board.
            if (!status.isGameOver()) {
                if (aktywna == -1 || aktywna == p) {
                    plansze[p].setBackground(new Color(173, 216, 230));
                    plansze[p].setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 3));
                } else {
                    plansze[p].setBackground(new Color(220, 220, 220));
                    plansze[p].setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
                }
            }

            //    TODO: Refactor later to use HTML-based tooltips.

           /*   Side-board move history
                    if (malaPlansza.isGameOver()) {
              Create a StringBuilder and initialize it with the tooltip text.
             The text uses HTML markup: <html> enables HTML rendering and <b> makes the heading bold,
             while <br> inserts a line break.
             Dzialanie.pozycja(p + 1) inserts the current board name or position into the heading.
               StringBuilder sb = new StringBuilder("<html><b>Historia planszy " + Dzialanie.pozycja(p + 1) + ":</b><br>");
                for (Dzialanie d : status.getHistoriaRuchow()) {
             For each action d belonging to board p, append the move number, player, and cell position to the tooltip.
              Action.position() may expect a zero-based index; +1 is correct only if the method expects a one-based cell number.
                     if (d.getPlansza() == p) {
                append() in Java adds data to the end of a text accumulator such as StringBuilder or StringBuffer.
              append() returns the same StringBuilder instance, allowing method calls to be chained.
                    sb.append(d.getNumerRuchu()).append(". ")
                           .append(d.getGracz()).append(" -> ")
                         .append(Dzialanie.pozycja(d.getPole() + 1))
                        .append("<br>");
                }
               }
                   sb.append("</html>");
                    plansze[p].setToolTipText(sb.toString());
               }
             aktualizacja przyciskow na malej planszy
            */

            for (int pole = 0; pole < 9; pole++) {
                int wiersz = pole / 3;
                int kolumna = pole % 3;
                Gracz gracz = status.getPole(p, wiersz, kolumna);
                JButton button = buttons[p][pole];

                button.setText("");
                button.setIcon(null);
                button.setDisabledIcon(null);
                button.setFont(new Font("Arial", Font.BOLD, 18));


                if (wygranyMalej != null) {
                    button.setEnabled(false);

                    if (pole == 4) {
                        ImageIcon icon = stworzIkone(wygranyMalej, 90);
                        button.setIcon(icon);
                        button.setDisabledIcon(icon);
                    }

                } else if (malaPlansza.isRemis()) {
                    button.setEnabled(false);

                    if (pole == 4) {
                        button.setText("=");
                        button.setFont(new Font("Arial", Font.BOLD, 42));
                    }

                } else if (gracz != null) {
                    ImageIcon icon = stworzIkone(gracz, 28);
                    button.setIcon(icon);
                    button.setDisabledIcon(icon);
                    button.setEnabled(false);

                } else {
                    button.setEnabled(status.czyMoznaWykonacRuch(p, wiersz, kolumna));
                }
            }
        }

        // Update the game status.
        if (status.getWygralNaDuzejPlansze() != null) {
            statusLabel.setText("Wygrywa: " + status.getWygralNaDuzejPlansze());
        } else if (status.isRemisDuzejPlanszy()) {
            statusLabel.setText("Remis!");
        } else {
            statusLabel.setText("Tura: " + status.getTerazGra());
        }
    }

    // KlawiaturaListener is used to update the status.
    public void ustawStatus(String tekst) {
        statusLabel.setText(tekst);
    }

    // If the game has ended, display the result dialog.
    private void sprawdzKoniec() {
        if (status.getWygralNaDuzejPlansze() != null) {
            JOptionPane.showMessageDialog(this, "Wygrywa gracz " + status.getWygralNaDuzejPlansze());
        } else if (status.isRemisDuzejPlanszy()) {
            JOptionPane.showMessageDialog(this, "Remis!");
        }
    }

    // Update the move-history list in the side panel.
    private void odswiezHistorie() {
        // Clears the list and repopulates it with the complete move history.
        historiaKomputer.clear();
        for (Dzialanie ruch : status.getHistoriaRuchow()) {
            historiaKomputer.addElement(ruch.getNumerRuchu() + ". Gracz " + ruch.getGracz() + " | plansza: " + Dzialanie.pozycja(ruch.getPlansza() + 1) + " | pole: " + Dzialanie.pozycja(ruch.getPole() + 1));
        }
    }

    @Override
    public void zapiszDoPliku() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("stan_gry.dat"))) {
            ZapisGry zapis = new ZapisGry(status, vsKomputer, poziomT);
            out.writeObject(zapis);
        } catch (Exception e) {
            System.out.println("Blad zapisu: " + e.getMessage());
        }
    }

    @Override
    public void wczytaj_z_pliku() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("stan_gry.dat"))) {
            ZapisGry zapis = (ZapisGry) in.readObject();
            status = zapis.getStatus();
            vsKomputer = zapis.isVsKomputer();
            poziomT = zapis.getPoziomT();
            komputer = new AI_komputer(poziomT);
        } catch (Exception e) {
            status = null;
        }
    }
}