 import acm.graphics.*;
import acm.program.GraphicsProgram;
import java.awt.event.KeyEvent;

public class breakout extends GraphicsProgram {

    private view canvas;
    private cotrollers controller;

    private bricks[][] bricks;

    public void init() {

        window();


        bricks = new bricks [5][8];

        for (int r = 0; r < 5; r++) {

            for (int c = 0; c < 8; c++) {

                int x = 39 + c * 91;
                int y = 60 + r * 31;

                bricks[r][c] = new bricks(x, y);
            }
        }


        canvas = new view(getGCanvas(), bricks);

        controller = new cotrollers(canvas, bricks);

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