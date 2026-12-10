import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class GamePanel extends JPanel {

    private final Main main;        // okno główne (do powrotu do menu)
    private int clicks = 0;         // test ile razy kliknieto

    public GamePanel(Main main) {
        this.main = main;
        setPreferredSize(new Dimension(Main.SCREEN_WIDTH, Main.SCREEN_HEIGHT));

        // Myszka
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    clicks++;
                    repaint();
                }
            }
        });

        
        // Esc = wyjście do menu
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "menu");
        getActionMap().put("menu", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                main.showMenu();
            }
        });
    }

    // Start gry 
    public void startNewGame() {
        clicks = 0;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0.create();
       

        // Tło
        g.setColor(GraphicsHelper.LIGHT_GREY);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Pasek
        g.setColor(GraphicsHelper.ORANGE);
        g.fillRect(0, 0, getWidth(), 90);
        GraphicsHelper.drawCenteredText(g, "GastroRush", new Rectangle(24, 6, 270, 78), 40, Color.WHITE);
        GraphicsHelper.drawCenteredText(g, "Esc – menu", new Rectangle(800, 25, 214, 40), 24, GraphicsHelper.YELLOW);

        // Napis na środku
        GraphicsHelper.drawCenteredText(g, "TU BEDZIE GIERKA",
                new Rectangle(0, 250, getWidth(), 120), 80, GraphicsHelper.ORANGE);
        GraphicsHelper.drawCenteredText(g, "Dziala klikanie w okienku: " + clicks,
                new Rectangle(0, 390, getWidth(), 60), 34, Color.BLACK);
        GraphicsHelper.drawCenteredText(g, "Naciśnij Esc, aby wrócić do menu.",
                new Rectangle(0, 460, getWidth(), 60), 34, Color.BLACK);
        g.dispose();
    }
}
