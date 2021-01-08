import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class ESCKeyListener extends KeyAdapter {
    public void keyPressed(KeyEvent e)
    {
        if (e.getKeyCode()== KeyEvent.VK_ESCAPE)
            System.out.println("Key pressed!");
    }
}