import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;

public class Box {
    private int number = -1;
    private boolean mine;
    private boolean visible;
    private boolean flag;
    private static final ArrayList<Color> colors = new ArrayList<>(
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
    private static final ImageIcon FlagImage = new ImageIcon("Assets/Flag.png");
    private static final ImageIcon MineImage = new ImageIcon("Assets/Mine.png");
    private static final ImageIcon IncorrectMineImage = new ImageIcon("Assets/IncorrectMine.png");

    private static final ArrayList<ImageIcon> images = new ArrayList<>(
            Arrays.asList(new ImageIcon("Assets/0.png"),
                    new ImageIcon("Assets/1.png"),
                    new ImageIcon("Assets/2.png"),
                    new ImageIcon("Assets/3.png"),
                    new ImageIcon("Assets/4.png"),
                    new ImageIcon("Assets/5.png"),
                    new ImageIcon("Assets/6.png"),
                    new ImageIcon("Assets/7.png"),
                    new ImageIcon("Assets/8.png"),
                    new ImageIcon("Assets/facingDown.png"),
                    new ImageIcon("Assets/flagged.png"),
                    new ImageIcon("Assets/Mine.png"))
    );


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
        BufferedImage scaledImage;
        if (mine && visible) {
            scaledImage = getScaledImage(images.get(11), sideLength);
            g.setColor(Color.BLACK);
            g.drawRect(x, y, sideLength, sideLength);
        } else if (flag) {
            scaledImage = getScaledImage(images.get(10), sideLength);
        } else if (!visible) {
            scaledImage = getScaledImage(images.get(9), sideLength);
        } else {
            scaledImage = getScaledImage(images.get(number), sideLength);
        }
        g.drawImage(scaledImage, x, y, sideLength, sideLength, null);
    }

//    public void draw(Graphics g, int x, int y, int sideLength) {
//        g.setColor(Color.BLACK);
//        g.drawRect(x, y, sideLength, sideLength);
//        g.setColor(Color.WHITE);
//        if (mine) {
//            //g.setColor(Color.RED);
//            BufferedImage scaledImage = getScaledImage(MineImage, sideLength);
//            g.drawImage(scaledImage, x, y, sideLength, sideLength, null);
//            return;
//        }
//        if (!visible) {
//            g.setColor(Color.GRAY);
//        }
//        if (flag) {
//            //g.setColor(Color.YELLOW);
//            BufferedImage scaledImage = getScaledImage(FlagImage, sideLength);
//            g.drawImage(scaledImage, x, y, sideLength, sideLength, null);
//            return;
//        }
//        g.fillRect(x, y, sideLength, sideLength);
//        if (!visible || flag) {
//            return;
//        }
//        if (number != 0) {
//            g.setColor(colors.get(number));
//            Font font = new Font("TimesRoman", Font.BOLD, sideLength / 2);
//            g.setFont(font);
//            String text = ((Integer) number).toString();
//            FontMetrics metrics = g.getFontMetrics(font);
//            g.drawString(text, x + (sideLength - metrics.stringWidth(text)) / 2, y + ((sideLength - metrics.getHeight()) / 2) + metrics.getAscent());
//        }
//    }

    private BufferedImage getScaledImage(ImageIcon imageIcon, int sideLength) {
        BufferedImage image = new BufferedImage(sideLength, sideLength, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = (Graphics2D) image.createGraphics();
        g2d.addRenderingHints(new RenderingHints(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY));
        g2d.drawImage(imageIcon.getImage(), 0, 0, sideLength, sideLength, null);

        return image;
    }
}
