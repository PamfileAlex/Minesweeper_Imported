import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MinesweeperMenu extends JFrame implements ActionListener {
    private CustomButton BeginnerButton, IntermediateButton, ExpertButton, ExitButton;
    private static int difficultyOption;
    //private static final JFrame frame = new JFrame();

    private static final int width = 1280;
    private static final int height = 720;
    private static final int buttonWidth = 200;
    private static final int buttonHeight = 50;

    public MinesweeperMenu() {
        this.setTitle("Minesweeper");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(width, height);
        Container frameContainer = this.getContentPane();
        //frameContainer.setLayout(null);

        initButtons(frameContainer);

        ImagePanel BackgroundImage = new ImagePanel("Assets/Background.jpg");
        this.add(BackgroundImage);

        this.setVisible(true);
        this.setResizable(false);
    }

    private void initButtons(Container frameContainer) {
        BeginnerButton = new CustomButton("Beginner");
        BeginnerButton.setBounds((width - buttonWidth) / 2, 200, buttonWidth, buttonHeight);
        frameContainer.add(BeginnerButton);

        IntermediateButton = new CustomButton("Intermediate");
        IntermediateButton.setBounds((width - buttonWidth) / 2, 270, buttonWidth, buttonHeight);
        frameContainer.add(IntermediateButton);

        ExpertButton = new CustomButton("Expert");
        ExpertButton.setBounds((width - buttonWidth) / 2, 340, buttonWidth, buttonHeight);
        frameContainer.add(ExpertButton);

        ExitButton = new CustomButton("Exit");
        ExitButton.setBounds((width - buttonWidth) / 2, 410, buttonWidth, buttonHeight);
        frameContainer.add(ExitButton);

        BeginnerButton.addActionListener(this);
        IntermediateButton.addActionListener(this);
        ExpertButton.addActionListener(this);
        ExitButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent actionEvent) {
        String key = actionEvent.getActionCommand();

        switch (key) {
            case "Beginner" -> {
                this.dispose();
                //this.setVisible(false);
                difficultyOption = 0;
                BeginnerButton.setEnter(false);
                initGame();
            }
            case "Intermediate" -> {
                this.dispose();
                difficultyOption = 1;
                IntermediateButton.setEnter(false);
                initGame();
            }
            case "Expert" -> {
                this.dispose();
                difficultyOption = 2;
                ExpertButton.setEnter(false);
                initGame();
            }
            default -> System.exit(0);
        }
    }

    private void initGame() {
        JFrame frame = new JFrame("Minesweeper");
        //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Minesweeper game = new Minesweeper(difficultyOption);
        frame.add(game);
        frame.setSize(game.getDimensions());
        frame.setResizable(false);
        frame.setVisible(true);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                MinesweeperMenu.super.setVisible(true);
            }
        });
    }

    public static void main(String[] args) {
        new MinesweeperMenu();
    }
}
