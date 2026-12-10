import java.awt.*;


public class GraphicsHelper {

    
    public static final Color BLACK = new Color(0x000000);        // tekst, ramki, przyciski
    public static final Color ORANGE = new Color(0xFF7F27);      // – tło menu, lada
    public static final Color YELLOW = new Color(0xFFD60A);      // – podświetlenia
    public static final Color LIGHT_GREY = new Color(0xD9D9D9);  //  – tło restauracji

    // Czcionka dobrana zeby miala polskie znaki
    public static Font font(int size) {
        return new Font("SansSerif", Font.BOLD, size);
    }

   
    public static void drawCenteredText(Graphics2D g, String text, Rectangle area,
                                        int fontSize, Color color) {
        String[] lines = text.split("\n");
        int lineHeight = area.height / lines.length;
        g.setColor(color);
        for (int i = 0; i < lines.length; i++) {
            Rectangle lineArea = new Rectangle(area.x, area.y + i * lineHeight, area.width, lineHeight);
            drawOneLine(g, lines[i], lineArea, fontSize);
        }
    }

    private static void drawOneLine(Graphics2D g, String text, Rectangle area, int fontSize) {
        int size = fontSize;
        FontMetrics fm;
        while (true) {
            g.setFont(font(size));
            fm = g.getFontMetrics();
            // zeby tekst sie zmiescil
            if ((fm.stringWidth(text) <= area.width - 8 && fm.getHeight() <= area.height + 6)) {
                break;
            }
            size--;
        }
        int x = area.x + (area.width - fm.stringWidth(text)) / 2;
        int y = area.y + (area.height - fm.getHeight()) / 2 + fm.getAscent();
        g.drawString(text, x, y);
    }

    
}
