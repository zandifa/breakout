 import acm.graphics.*;
import acm.program.GraphicsProgram;
import java.awt.event.KeyEvent;

public class breakout extends GraphicsProgram {

    private view canvas;
    private cotrollers controller;

    public void init() {
        window();

        canvas = new view(getGCanvas());
        controller = new cotrollers(canvas);

        addKeyListeners();
    }

    private void window() {
        setSize(constant_numbers.width, constant_numbers.height);
    }

    public void run() {
        while (true) {
            controller.tick();
            pause(17);
        }
    }

    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            controller.setMovingLeft(true);
        }

        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            controller.setMovingRight(true);
        }

        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            controller.amade();
        }

        if (e.getKeyCode() == KeyEvent.VK_R) {
            controller.reset();
        }
    }

    public void keyReleased(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            controller.setMovingLeft(false);
        }

        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            controller.setMovingRight(false);
        }
    }

    public static void main(String[] args) {
        new breakout().start(args);
    }
}