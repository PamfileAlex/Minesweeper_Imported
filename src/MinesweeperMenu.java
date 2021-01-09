import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MinesweeperMenu extends JFrame implements ActionListener {
    private CustomButton BeginnerButton, IntermediateButton, ExpertButton, CustomDiffButton, ExitButton;
    private static int difficultyOption;

    private static final int width = 1280;
    private static final int height = 720;
    private static final int buttonWidth = 200;
    private static final int buttonHeight = 60;

    public MinesweeperMenu() {
        this.setTitle("Minesweeper");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(width, height);
        Container frameContainer = this.getContentPane();

        initButtons(frameContainer);

        ImagePanel BackgroundImage = new ImagePanel("Assets/Background.jpg");
        this.add(BackgroundImage);

        this.setVisible(true);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }

    private void initButtons(Container frameContainer) {
        BeginnerButton = new CustomButton("Beginner");
        BeginnerButton.setBounds(40, 150, buttonWidth, buttonHeight);
        frameContainer.add(BeginnerButton);

        IntermediateButton = new CustomButton("Intermediate");
        IntermediateButton.setBounds(40, 220, buttonWidth, buttonHeight);
        frameContainer.add(IntermediateButton);

        ExpertButton = new CustomButton("Expert");
        ExpertButton.setBounds(40, 290, buttonWidth, buttonHeight);
        frameContainer.add(ExpertButton);

        CustomDiffButton = new CustomButton("Custom");
        CustomDiffButton.setBounds(40, 360, buttonWidth, buttonHeight);
        frameContainer.add(CustomDiffButton);

        ExitButton = new CustomButton("Exit");
        ExitButton.setBounds(40, 430, buttonWidth, buttonHeight);
        frameContainer.add(ExitButton);

        BeginnerButton.addActionListener(this);
        IntermediateButton.addActionListener(this);
        ExpertButton.addActionListener(this);
        CustomDiffButton.addActionListener(this);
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
            case "Custom" -> {
                this.dispose();
                difficultyOption = 3;
                ExpertButton.setEnter(false);
                initGame();
            }
            default -> System.exit(0);
        }
    }

    private void initGame() {
        JFrame frame = new JFrame("Minesweeper");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Minesweeper game = new Minesweeper(difficultyOption);
        frame.add(game);
        frame.setSize(game.getDimensions());
        frame.setResizable(false);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                MinesweeperMenu.this.setVisible(true);
            }
        });
    }

    public static void main(String[] args) {
        new MinesweeperMenu();
    }
}
