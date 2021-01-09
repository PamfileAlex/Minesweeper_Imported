import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.Timer;

public class Minesweeper extends JPanel {
    private final ArrayList<ArrayList<Box>> matrix;
    private int height;
    private int width;
    private int mineNumber;
    private int remainingFlags;
    private int flags;
    private int interval = 0;
    private Timer timer;
    private boolean isRunning = false;

    static private final ArrayList<Difficulty> difficulties = new ArrayList<>(
            Arrays.asList(new Difficulty(9, 9, 10),
                    new Difficulty(16, 16, 40),
                    new Difficulty(16, 30, 99)));

    public Minesweeper(int difficultyOption) {
        clearMatrix();
        //selectDifficulty();

        setDifficulty(difficultyOption);

        matrix = new ArrayList<>(width);
        matrix.ensureCapacity(height);
        for (int indexRows = 0; indexRows < height; ++indexRows) {
            matrix.add(new ArrayList<>(width));
            for (int indexColumns = 0; indexColumns < width; ++indexColumns) {
                matrix.get(indexRows).add(new Box());
            }
        }
//        generateMines();
//        generateNumbers();

        addMouseListener(mouseAdapter);

        CustomButton reset = new CustomButton("Restart");
        reset.setBounds(width / 2 - 10, 10, 20, 10);
        reset.setFont(getFont().deriveFont(12.0f));
        this.add(reset);
        reset.addActionListener(e -> {
            restart();
        });
    }

    private void setDifficulty(int difficultyOption) {
        if (difficultyOption < difficulties.size()) {
            Difficulty difficulty = difficulties.get(difficultyOption);
            height = difficulty.getHeight();
            width = difficulty.getWidth();
            mineNumber = difficulty.getMineNumber();
        } else {
            UIManager.put("TextField.background", Color.WHITE);
            UIManager.put("TextField.border", BorderFactory.createCompoundBorder(
                    new CustomBorder(),
                    new EmptyBorder(new Insets(4,4,4,4))));
            JPanel p = new JPanel();
            JTextField heightText = new JTextField(3);
            JTextField widthText = new JTextField(3);
            JTextField mineText = new JTextField(3);
//            heightText.setBounds(heightText.getX(),heightText.getY(),40,10);
//            heightText.setMaximumSize(new Dimension(3,10));
            heightText.setSize(3,10);

            Object[] msg = {"Height:", heightText, "Width:", widthText, "Mines:", mineText};

            int result = JOptionPane.showConfirmDialog(
                    null,
                    msg,
                    "Custom Difficulty",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.YES_OPTION) {
                try {
                    height = Integer.parseInt(heightText.getText());
                    width = Integer.parseInt(widthText.getText());
                    mineNumber = Integer.parseInt(mineText.getText());
                } catch (NumberFormatException exc) {
                    exc.printStackTrace();
                    System.out.println("Error for custom difficulty");
                }
            } else {
                System.out.println("Canceled");
            }
        }
        if (mineNumber >= height * width) {
            mineNumber = height * width - 9;
        }
        remainingFlags = mineNumber;
        flags = mineNumber;
    }

    private void Timer() {
        int delay = 1000;
        int period = 1000;
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                ++interval;
                repaint();
            }
        }, delay, period);
    }

    private final MouseAdapter mouseAdapter = new MouseAdapter() {
        public void mousePressed(MouseEvent mouseEvent) {
            Position position = getPosition(mouseEvent.getPoint());
            if (position == null) {
                return;
            }
            if (!isRunning) {
                Timer();
                isRunning = true;
                generateMines(position);
                generateNumbers();
            }
            if (SwingUtilities.isLeftMouseButton(mouseEvent)) {
                leftMousePressed(position);
            } else if (SwingUtilities.isRightMouseButton(mouseEvent)) {
                rightMousePressed(position);
            }
//            if (remainingFlags != 0) {
//                return;
//            }
            if (checkForWin()) {
                System.out.println("YOU WON");
                removeMouseListener(mouseAdapter);
                timer.cancel();
                repaint();
            }
        }
    };

    private void leftMousePressed(Position position) {
        Box box = matrix.get(position.getRow()).get(position.getColumn());
        if (box.hasFlag()) {
            return;
        }
        if (box.hasMine()) {
            System.out.println("GAME OVER");
            showMines();
        }
        show(position.getRow(), position.getColumn());
        repaint();
    }

    private void rightMousePressed(Position position) {
        Box box = matrix.get(position.getRow()).get(position.getColumn());
        if (box.hasFlag()) {
            box.setFlag(false);
            ++remainingFlags;
            repaint();
            return;
        }
        if (remainingFlags == 0 || box.isVisible()) {
            return;
        }
        box.setFlag(true);
        --remainingFlags;
        repaint();
    }

    public void selectDifficulty() {
        Object[] options = {"Beginner", "Intermediate", "Expert"};
        int option;
        do {
            option = JOptionPane.showOptionDialog(null,
                    "Beginner, Intermediate or Expert?",
                    "Select Difficulty",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null, options,
                    options[0]);
            if (option == -1) {
                System.out.println("You didn't choose one!");
            } else {
                break;
            }
        } while (true);
        Difficulty difficulty = difficulties.get(option);
        height = difficulty.getHeight();
        width = difficulty.getWidth();
        mineNumber = difficulty.getMineNumber();
        remainingFlags = mineNumber;
        flags = mineNumber;
    }

    private boolean checkForWin() {
        int counter = 0;
        ArrayList<Box> boxes = new ArrayList<>();
        for (ArrayList<Box> row : matrix) {
            for (Box box : row) {
                if (!box.isChecked()) {
                    //return false;
                    ++counter;
                    if (counter > remainingFlags) {
                        return false;
                    }
                    boxes.add(box);
                }
            }
        }
        if (counter == remainingFlags) {
            for (Box box : boxes) {
                box.setFlag(true);
            }
            remainingFlags = 0;
            return true;
        }
        return false;
    }

    private void showMines() {
        for (ArrayList<Box> row : matrix) {
            for (Box box : row) {
                if (box.hasMine()) {
                    box.setVisible(true);
                }
            }
        }
        removeMouseListener(mouseAdapter);
        timer.cancel();
    }

    private Position getPosition(Point mousePoint) {
        for (int indexRows = 0; indexRows < height; ++indexRows) {
            for (int indexColumns = 0; indexColumns < width; ++indexColumns) {
                if (mousePoint.getX() >= (indexColumns + 1) * Box.sideLength + Box.distance * indexColumns &&
                        mousePoint.getX() <= (indexColumns + 2) * Box.sideLength + Box.distance * indexColumns &&
                        mousePoint.getY() >= (indexRows + 1) * Box.sideLength + Box.distance * indexRows &&
                        mousePoint.getY() <= (indexRows + 2) * Box.sideLength + Box.distance * indexRows) {
                    return new Position(indexRows, indexColumns);
                }
            }
        }
        return null;
    }

    private void clearMatrix() {
        if (matrix == null) {
            return;
        }
        for (ArrayList<Box> array : matrix)
            array.clear();
        matrix.clear();
    }

    public Dimension getDimensions() {
        return new Dimension((width + 3) * Box.sideLength + Box.distance * width - 30,
                (height + 3) * Box.sideLength + Box.distance * height - Box.distance);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setFont(new Font("TimesRoman", Font.BOLD, Box.sideLength / 2));
        g.drawString(Integer.toString(remainingFlags), Box.sideLength + Box.distance * 2, Box.sideLength * 2 / 3);
        g.drawString(Integer.toString(interval), getDimensions().width - Box.sideLength * 2, Box.sideLength * 2 / 3);
        for (int row = 0; row < matrix.size(); ++row) {
            for (int column = 0; column < matrix.get(row).size(); ++column) {
                matrix.get(row).get(column).draw(g, (column + 1) * Box.sideLength + Box.distance * column,
                        (row + 1) * Box.sideLength + Box.distance * row);
            }
        }
    }

    private void restart() {
        removeMouseListener(mouseAdapter);
        addMouseListener(mouseAdapter);
        resetMatrix();
//        generateMines();
//        generateNumbers();
        remainingFlags = flags;
        interval = 0;
        if (timer != null) {
            timer.cancel();
        }
        //Timer();
        isRunning = false;
        repaint();
    }

    private void resetMatrix() {
        for (ArrayList<Box> row : matrix) {
            for (Box box : row) {
                box.setNumber(0);
                box.setMine(false);
                box.setVisible(false);
                box.setFlag(false);
            }
        }
    }

    private void generateMines(Position position) {
        int remainingMines = mineNumber;
        do {
            Random rand = new Random();
            int row = rand.nextInt(height);
            int column = rand.nextInt(width);
            if (row >= position.getRow() - 1 && row <= position.getRow() + 1 &&
                    column >= position.getColumn() - 1 && column <= position.getColumn() + 1) {
                continue;
            }
            Box box = matrix.get(row).get(column);
            if (!box.hasMine()) {
                box.setMine(true);
                --remainingMines;
            }
        } while (remainingMines != 0);
    }

    private void generateNumbers() {
        for (int indexRows = 0; indexRows < height; ++indexRows) {
            for (int indexColumns = 0; indexColumns < width; ++indexColumns) {
                matrix.get(indexRows).get(indexColumns).setNumber(getNumber(indexRows, indexColumns));
            }
        }
    }

    private int getNumber(int row, int column) {
        if (matrix.get(row).get(column).hasMine()) {
            return 0;
        }
        int count = 0;
        count += checkBox(row - 1, column - 1);
        count += checkBox(row - 1, column);
        count += checkBox(row - 1, column + 1);
        count += checkBox(row, column + 1);
        count += checkBox(row + 1, column + 1);
        count += checkBox(row + 1, column);
        count += checkBox(row + 1, column - 1);
        count += checkBox(row, column - 1);
        return count;
    }

    private int checkBox(int row, int column) {
        if (row >= 0 && row < height && column >= 0 && column < width) {
            if (matrix.get(row).get(column).hasMine()) {
                return 1;
            }
        }
        return 0;
    }

    private boolean checkPosition(int row, int column) {
        return row >= 0 && row < height && column >= 0 && column < width;
    }

    private void show(int row, int column) {
        Queue<Position> queue = new LinkedList<>();
        queue.add(new Position(row, column));
        while (!queue.isEmpty()) {
            Position current = queue.poll();
            Box box = matrix.get(current.getRow()).get(current.getColumn());
            box.setVisible(true);
            if (box.getNumber() != 0 || box.hasMine()) {
                continue;
            }
            //showCheck(queue, current.getRow() - 1, current.getColumn() - 1);
            showCheck(queue, current.getRow() - 1, current.getColumn());
            //showCheck(queue, current.getRow() - 1, current.getColumn() + 1);
            showCheck(queue, current.getRow(), current.getColumn() + 1);
            //showCheck(queue, current.getRow() + 1, current.getColumn() + 1);
            showCheck(queue, current.getRow() + 1, current.getColumn());
            //showCheck(queue, current.getRow() + 1, current.getColumn() - 1);
            showCheck(queue, current.getRow(), current.getColumn() - 1);

            if (box.getNumber() == 0) {
                showCheck(queue, current.getRow() - 1, current.getColumn() - 1);
                showCheck(queue, current.getRow() - 1, current.getColumn() + 1);
                showCheck(queue, current.getRow() + 1, current.getColumn() + 1);
                showCheck(queue, current.getRow() + 1, current.getColumn() - 1);
            }
        }
    }

    private void showCheck(Queue<Position> queue, int row, int column) {
        if (!checkPosition(row, column)) {
            return;
        }
        Box box = matrix.get(row).get(column);
        if (!box.isVisible() && !box.hasMine())
            queue.add(new Position(row, column));
    }
}
