import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;



public class MenuPanel extends JPanel {

    // lista mozliwych stanow
    private enum Screen { MAIN, SCORES }

    private final Main main;                   // referencja do okna
    private Screen screen = Screen.MAIN;       // który widok teraz jest

    // Przyciski: GameButton(napis, x, y, szerokość, wysokość, wielkość liter)
    private final GameButton playButton = new GameButton("Graj", 70, 590, 210, 90, 38).flat();
    private final GameButton scoresButton = new GameButton("Wyniki", 407, 590, 210, 90, 38).flat();
    private final GameButton exitButton = new GameButton("Wyjdź", 744, 590, 210, 90, 38).flat();
    private final GameButton backButton = new GameButton("Wróć", 362, 672, 300, 72, 32);

    public MenuPanel(Main main) {
        this.main = main;
        setPreferredSize(new Dimension(Main.SCREEN_WIDTH, Main.SCREEN_HEIGHT));

        //myszka
        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {      // ruch kursora
                updateHover(e.getPoint());
                repaint();                              // odswiezanie ekranu
            }

            @Override
            public void mousePressed(MouseEvent e) {    // klikanie
                if (SwingUtilities.isLeftMouseButton(e)) {
                    handleClick(e.getPoint());
                }
            }
        };
        addMouseListener(mouse);          
        addMouseMotionListener(mouse);    // sluchanie myszki

        // Klawiatura
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "wroc");
        getActionMap().put("wroc", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (screen != Screen.MAIN) {
                    showMainScreen();
                }
            }
        });
    }

    /** Wywoływane przez Main, gdy wracamy do menu (np. z gry klawiszem Esc). */
    public void showMainScreen() {
        screen = Screen.MAIN;
        clearHover();
        repaint();
    }

    // Lista przycisków aktywnych na bieżącym widoku
    private GameButton[] activeButtons() {
        if (screen == Screen.MAIN) {
            return new GameButton[]{playButton, scoresButton, exitButton};
        }
        return new GameButton[]{backButton};
    }

    private void updateHover(Point p) {
        clearHover();
        for (GameButton b : activeButtons()) {
            b.updateHover(p);
        }
    }

    private void clearHover() {
        GameButton[] all = {playButton, scoresButton, exitButton, backButton};
        for (GameButton b : all) {
            b.clearHover();
        }
    }

    // reakcja na klikanie
    private void handleClick(Point p) {
        switch (screen) {
            case MAIN:
                if (playButton.contains(p)) {
                    main.startGame();                           // rozpocznij grę!
                } else if (scoresButton.contains(p)) {
                    screen = Screen.SCORES;
                } else if (exitButton.contains(p)) {
                    System.exit(0);                             // zamknij program
                }
                break;

            case SCORES:
                if (backButton.contains(p)) {
                    screen = Screen.MAIN;
                }
                break;
        }
            
        repaint();
    }

    // =====================================================================
    //  RYSOWANIE
    // =====================================================================
    // paintComponent jest wywoływana przez Swinga za każdym razem, gdy trzeba
    // odświeżyć ekran (np. po wywołaniu repaint()).
    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0.create();
        

        // Tło menu: na razie jednolity pomarańczowy kolor (własną grafikę dodamy w tygodniu 2)
        g.setColor(GraphicsHelper.ORANGE);
        g.fillRect(0, 0, getWidth(), getHeight());

        if (screen == Screen.MAIN) {
            drawMainScreen(g);
        } else {
            drawScoresScreen(g);
        }
        g.dispose();
    }

    private void drawMainScreen(Graphics2D g) {
    // Logo narazie brzydkie
    GraphicsHelper.drawCenteredText(g, "GASTRORUSH",
            new Rectangle(0, 250, getWidth(), 160), 96, Color.WHITE);

    // Przyciski Graj / Wyniki / Wyjdź
    for (GameButton b : activeButtons()) {
        b.draw(g);
    }
}

    

    // Biały zaokrąglony panel z granatową ramką – tło dla tekstów (duży kontrast)
    private void drawWhitePanel(Graphics2D g, Rectangle r) {
        g.setColor(Color.WHITE);
        g.fillRoundRect(r.x, r.y, r.width, r.height, 36, 36);
        Stroke old = g.getStroke();
        g.setColor(GraphicsHelper.BLACK);
        g.setStroke(new BasicStroke(4f));
        g.drawRoundRect(r.x, r.y, r.width, r.height, 36, 36);
        g.setStroke(old);
    }

    // Ekran wyników
    private void drawScoresScreen(Graphics2D g) {
        Rectangle panel = new Rectangle(40, 30, 944, 625);
        drawWhitePanel(g, panel);

        GraphicsHelper.drawCenteredText(g, "Wyniki",
                new Rectangle(panel.x, panel.y + 10, panel.width, 60), 46, GraphicsHelper.BLACK);
        GraphicsHelper.drawCenteredText(g, "Tu beda wyniki",
                new Rectangle(panel.x + 40, panel.y + 200, panel.width - 80, 80), 32, Color.BLACK);

        backButton.draw(g);
    }
}
