import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MinesweeperMenu extends JFrame implements ActionListener {
    private CustomButton BeginnerButton, IntermediateButton, ExpertButton, ExitButton;
    private static int difficultyOption;
    //private static final JFrame frame = new JFrame();

    private static final int width = 1280;
    private static final int height = 720;
    private static final int buttonWidth = 200;
    private static final int buttonHeight = 50;

    public MinesweeperMenu() {
        this.setSize(width, height);
        Container frameContainer = this.getContentPane();
        //frameContainer.setLayout(null);

        initButtons(frameContainer);

        ImagePanel BackgroundImage = new ImagePanel("Assets/MinesweeperBackground.jpg");
        this.add(BackgroundImage);

        this.setVisible(true);
        this.setResizable(false);
    }

    private void initButtons(Container frameContainer) {
        BeginnerButton = new CustomButton("Beginner");
        BeginnerButton.setBounds((width - buttonWidth) / 2, 50, buttonWidth, buttonHeight);
        frameContainer.add(BeginnerButton);

        IntermediateButton = new CustomButton("Intermediate");
        IntermediateButton.setBounds((width - buttonWidth) / 2, 150, buttonWidth, buttonHeight);
        frameContainer.add(IntermediateButton);

        ExpertButton = new CustomButton("Expert");
        ExpertButton.setBounds((width - buttonWidth) / 2, 250, buttonWidth, buttonHeight);
        frameContainer.add(ExpertButton);

        ExitButton = new CustomButton("Exit");
        ExitButton.setBounds((width - buttonWidth) / 2, 350, buttonWidth, buttonHeight);
        frameContainer.add(ExitButton);

        BeginnerButton.addActionListener(this);
        IntermediateButton.addActionListener(this);
        ExpertButton.addActionListener(this);
        ExitButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        String key = e.getActionCommand();

        if (key == "Beginner") {
            //this.dispose();
            this.setVisible(false);
            difficultyOption = 0;
            initUI();
            this.setVisible(true);
        } else if (key == "Intermediate") {
            this.dispose();
            difficultyOption = 1;
            initUI();
        } else if (key == "Expert") {
            this.dispose();
            difficultyOption = 2;
            initUI();
        } else
            System.exit(0);
    }

    private static void initUI() {
        JFrame frame = new JFrame("Minesweeper");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Minesweeper game = new Minesweeper(difficultyOption);
        frame.add(game);
        frame.addKeyListener(new ESCKeyListener());
        frame.setSize(game.getDimensions());
        frame.setResizable(false);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new MinesweeperMenu();
    }
}
