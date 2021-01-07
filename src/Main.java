import javax.swing.*;

public class Main {

    private static void initUI() {
        JFrame frame = new JFrame("Minesweeper");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Minesweeper game = new Minesweeper();
        frame.add(game);
        frame.setSize(game.getDimensions());
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::initUI);
    }
}
