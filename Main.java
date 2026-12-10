import javax.swing.*;
import java.awt.*;


public class Main extends JFrame {

    // rozmiar okna
    public static final int SCREEN_WIDTH = 1024;
    public static final int SCREEN_HEIGHT = 768;

    // Nazwy kart
    private static final String CARD_MENU = "menu";
    private static final String CARD_GAME = "gra";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cards = new JPanel(cardLayout);   // panel-talia z kartami
    private final MenuPanel menuPanel;
    private final GamePanel gamePanel;

    //konstruktor okna i ekranow
    public Main() {
        super("GastroRush");                      // napis na pasku okna

        menuPanel = new MenuPanel(this);          // "this" przekazuje to okno panelom
        gamePanel = new GamePanel(this);

        cards.add(menuPanel, CARD_MENU);          // dokładamy karty do talii
        cards.add(gamePanel, CARD_GAME);
        add(cards);                               // talia trafia do okna

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // krzyżyk zamyka program
        setResizable(false);                      // stały rozmiar okna
        pack();                                   // dopasuj okno do rozmiaru paneli
        setLocationRelativeTo(null);              // wyśrodkuj okno na ekranie

        showMenu();                               // na początku pokazujemy menu
        setVisible(true);                         // pokaż okno
    }

    // Pokazuje główne menu
    public void showMenu() {
        menuPanel.showMainScreen();
        cardLayout.show(cards, CARD_MENU);
    }

    // Rozpoczyna nową grę
    public void startGame() {
        gamePanel.startNewGame();
        cardLayout.show(cards, CARD_GAME);
        gamePanel.requestFocusInWindow();
    }

    //Start proogramu
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}
