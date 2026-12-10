import java.awt.*;


public class GameButton {

    private String text;                    // napis na przycisku
    private final Rectangle bounds;         // położenie i rozmiar
    private final int fontSize;             // wielkość liter
    private boolean hover = false;          // czy myszka nad przyciskiem
    private boolean visible = true;         // czy przycisk widoczny i aktywny
    private boolean flat = false;           // czy przycisk ma swoj plaski styl

    //kolor przyciskow
    private static final Color FLAT_YELLOW = new Color(0xFFF200);

    
    public GameButton(String text, int x, int y, int width, int height, int fontSize) {
        this.text = text;
        this.bounds = new Rectangle(x, y, width, height);
        this.fontSize = fontSize;
    }

    
    public GameButton flat() {
        this.flat = true;
        return this;
    }

    

    public void setText(String text) {
        this.text = text;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
        if (!visible) {
            hover = false;
        }
    }

    public boolean isVisible() {
        return visible;
    }

    // czy kursor na przycisku
    public boolean contains(Point p) {
        return visible && bounds.contains(p);
    }

    // podswietlanie
    public void updateHover(Point p) {
        hover = visible && bounds.contains(p);
    }

    public void clearHover() {
        hover = false;
    }

    
    public boolean isHovered() {
        return hover;
    }

    // rysowanie porzycisku
    public void draw(Graphics2D g) {
        if (!visible) {
            return;                                   // niewidoczny – nic nie rysujemy
        }
        if (flat) {
            drawFlat(g);                              // styl prostokatow
            return;
        }

        Color fill = GraphicsHelper.YELLOW ;
        Color textColor = Color.BLACK;
        Color border = Color.BLACK;

        g.setColor(fill);
        g.fillRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, 30, 30);

        Stroke oldStroke = g.getStroke();
        g.setColor(border);
        g.setStroke(new BasicStroke(hover ? 5f : 3f));
        g.drawRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, 30, 30);
        g.setStroke(oldStroke);

        GraphicsHelper.drawCenteredText(g, text, bounds, fontSize, textColor);
    }

    // Prostokat dostaje taka ramke czarna po najechaniu
    private void drawFlat(Graphics2D g) {
        g.setColor(FLAT_YELLOW);
        g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);

        if (hover) {
            Stroke oldStroke = g.getStroke();
            g.setColor(Color.BLACK);
            g.setStroke(new BasicStroke(6f));
            g.drawRect(bounds.x + 3, bounds.y + 3, bounds.width - 6, bounds.height - 6);
            g.setStroke(oldStroke);
        }
        GraphicsHelper.drawCenteredText(g, text, bounds, fontSize, Color.BLACK);
    }
}
