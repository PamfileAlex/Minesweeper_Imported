import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class Box {
    private int number;
    private boolean mine;
    private boolean visible;
    private boolean flag;
    static private final ArrayList<Color> colors = new ArrayList<>(
            Arrays.asList(null,
                    Color.BLUE,
                    Color.GREEN,
                    Color.RED,
                    new Color(6, 19, 154),
                    new Color(142, 18, 18),
                    new Color(14, 150, 161),
                    Color.BLACK,
                    new Color(195, 3, 238),
                    Color.YELLOW));

    public Box() {
        this.number = 0;
        this.mine = false;
        this.visible = false;
        this.flag = false;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public boolean hasMine() {
        return mine;
    }

    public void setMine(boolean mine) {
        this.mine = mine;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public boolean hasFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }

    public boolean isChecked() {
        return visible || flag;
    }

    public void draw(Graphics g, int x, int y, int sideLength) {
        g.setColor(Color.WHITE);
        if (mine) {
            g.setColor(Color.RED);
        }
        if (!visible) {
            g.setColor(Color.GRAY);
        }
        if (flag) {
            g.setColor(Color.YELLOW);
        }
        g.fillRect(x, y, sideLength, sideLength);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, sideLength, sideLength);
        if (!visible || flag) {
            return;
        }
        if (number != 0) {
            g.setColor(colors.get(number));
            Font font = new Font("TimesRoman", Font.BOLD, sideLength / 2);
            g.setFont(font);
            String text = ((Integer) number).toString();
            FontMetrics metrics = g.getFontMetrics(font);
            g.drawString(text, x + (sideLength - metrics.stringWidth(text)) / 2, y + ((sideLength - metrics.getHeight()) / 2) + metrics.getAscent());
        }
    }
}
