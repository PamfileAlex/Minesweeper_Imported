import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Minesweeper extends JPanel {
    private final ArrayList<ArrayList<Box>> matrix;
    private int height;
    private int width;
    private int mineNumber;
    private final int sideLength = 40;
    private final int distance = 5;
    private int remainingFlags;
    private int flags;

    static private final ArrayList<Difficulty> difficulties = new ArrayList<>(
            Arrays.asList(new Difficulty(9, 9, 10),
                    new Difficulty(16, 16, 40),
                    new Difficulty(16, 30, 99)));

    public Minesweeper() {
        clearMatrix();
        selectDifficulty();
        matrix = new ArrayList<>(width);
        matrix.ensureCapacity(height);
        for (int indexRows = 0; indexRows < height; indexRows++) {
            matrix.add(new ArrayList<>(width));
            for (int indexColumns = 0; indexColumns < width; indexColumns++) {
                matrix.get(indexRows).add(new Box());
            }
        }
        generateMines();
        generateNumbers();

        addMouseListener(mouseAdapter);

        JButton reset = new JButton("Restart");
        this.add(reset);
        reset.addActionListener(e -> {
            restart();
        });
    }

    private final MouseAdapter mouseAdapter = new MouseAdapter() {
        public void mousePressed(MouseEvent mouseEvent) {
            Position position = getPosition(mouseEvent.getPoint());
            if (position == null) {
                return;
            }
            if (SwingUtilities.isLeftMouseButton(mouseEvent)) {
                leftMousePressed(position);
            } else if (SwingUtilities.isRightMouseButton(mouseEvent)) {
                rightMousePressed(position);
            }
        }
    };

    private void leftMousePressed(Position position) {
        Box box = matrix.get(position.getRow()).get(position.getColumn());
        if(box.hasFlag()){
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
        if (remainingFlags == 0) {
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
            if (option > 2) {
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

    private void showMines() {
        for (ArrayList<Box> row : matrix) {
            for (Box box : row) {
                if (box.hasMine()) {
                    box.setVisible(true);
                }
            }
        }
        removeMouseListener(mouseAdapter);
    }

    private Position getPosition(Point mousePoint) {
        for (int indexRows = 0; indexRows < height; indexRows++) {
            for (int indexColumns = 0; indexColumns < width; indexColumns++) {
                if (mousePoint.getX() >= (indexColumns + 1) * sideLength + distance * indexColumns &&
                        mousePoint.getX() <= (indexColumns + 2) * sideLength + distance * indexColumns &&
                        mousePoint.getY() >= (indexRows + 1) * sideLength + distance * indexRows &&
                        mousePoint.getY() <= (indexRows + 2) * sideLength + distance * indexRows) {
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
        return new Dimension((width + 2) * sideLength + distance * width, (height + 3) * sideLength + distance * height);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int row = 0; row < matrix.size(); row++)
            for (int column = 0; column < matrix.get(row).size(); column++) {
                matrix.get(row).get(column).draw(g, (column + 1) * sideLength + distance * column, (row + 1) * sideLength + distance * row, sideLength);
            }
    }

    private void restart() {
        removeMouseListener(mouseAdapter);
        addMouseListener(mouseAdapter);
        resetMatrix();
        generateMines();
        generateNumbers();
        remainingFlags = flags;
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

    private void generateMines() {
        int remainingMines = mineNumber;
        do {
            Random rand = new Random();
            int row = rand.nextInt(height);
            int column = rand.nextInt(width);
            Box box = matrix.get(row).get(column);
            if (!box.hasMine()) {
                box.setMine(true);
                --remainingMines;
            }
        } while (remainingMines != 0);
    }

    private void generateNumbers() {
        for (int indexRows = 0; indexRows < height; indexRows++) {
            for (int indexColumns = 0; indexColumns < width; indexColumns++) {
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
