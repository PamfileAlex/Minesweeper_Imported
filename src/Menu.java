import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;


public class Menu extends JFrame implements ActionListener {
    private JLabel titleL;
    private JButton Beginner, Intermediate, Expert, exitB;
    private static int difficultyOption;

    static JFrame frame1 = new JFrame();

    public Menu() {
        frame1.setSize(500, 250);

        Container mainP = frame1.getContentPane();
        mainP.setLayout(null);

        titleL = new JLabel("WELCOME");
        Beginner = new JButton("Beginner");
        Intermediate = new JButton("Intermediate");
        Expert = new JButton("Expert");
        exitB = new JButton("Exit");


//        mainP.add(titleL);
//        titleL.setFont(new Font("Chiller", Font.BOLD, 50));
//        titleL.setBounds(100, 30, 200, 50);
//
//        mainP.add(Beginner);
//        Beginner.setBounds(200, 80, 100, 20);
//
//        mainP.add(Intermediate);
//        Intermediate.setBounds(200, 100, 100, 20);
//
//        mainP.add(Expert);
//        Expert.setBounds(200, 120, 100, 20);
//
//        mainP.add(exitB);
//        exitB.setMnemonic(KeyEvent.VK_E);
//        exitB.setBounds(200, 140, 100, 20);

        CustomButton customButton = new CustomButton("");
        customButton.setText("Test");
        JLabel jLabel = new JLabel("Text");
        mainP.add(jLabel);
        customButton.setBounds(50,50,100,30);
        mainP.add(customButton);


        Beginner.addActionListener(this);
        Intermediate.addActionListener(this);
        Expert.addActionListener(this);
        exitB.addActionListener(this);

        frame1.setVisible(true);
        frame1.setResizable(false);
    }


    public void actionPerformed(ActionEvent e) {
        String key = e.getActionCommand();

        if (key == "Beginner") {
            frame1.dispose();
            //new SpaceShipMain();
            difficultyOption = 0;
            initUI();
        } else if (key == "Intermediate") {
            frame1.dispose();
            difficultyOption = 1;
            initUI();
        } else if (key == "Expert") {
            frame1.dispose();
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
        frame.setSize(game.getDimensions());
        frame.setResizable(false);
        frame.setVisible(true);
    }

//    public static void main(String[] args) throws IOException {
//        //new Menu();
//        //BufferedImage myImage = ImageIO.read(new File("Assets/MinesweeperBackground.jpg"));
//        JFrame myJFrame = new JFrame("Image pane");
//        ImagePanel myPanel = new ImagePanel("Assets/MinesweeperBackground.jpg");
//        myJFrame.add(myPanel);
//        myJFrame.setVisible(true);
//        myJFrame.setResizable(false);
//        myJFrame.setSize(1280,720);
//    }
}