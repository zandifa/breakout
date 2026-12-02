import acm.graphics.GCanvas;
import acm.graphics.GRect;
import acm.graphics.GOval;
import acm.graphics.GLabel;
import java.awt.Color;

public class view {

    private GRect shekl_paddle;
    private GOval shekl_ball;

    private GRect[][] brickShapes;

    private GLabel scoreLabel;

    public view(GCanvas canvas,bricks[][] bricks) {

        // Paddle
        shekl_paddle = new GRect(
                constant_numbers.paddle_width,
                constant_numbers.paddle_height);

        shekl_paddle.setFilled(true);
        canvas.add(shekl_paddle);

        // Ball
        shekl_ball = new GOval(
                constant_numbers.d_ball,
                constant_numbers.d_ball);

        shekl_ball.setColor(Color.pink);
        shekl_ball.setFilled(true);

        canvas.add(shekl_ball);

        // Bricks
        brickShapes = new GRect[5][8];

        for (int r = 0; r < 5; r++) {

            for (int c = 0; c < 8; c++) {

                int x = 39 + c * 91;
                int y = 60 + r * 31;

                brickShapes[r][c] =
                        new GRect(x, y, 85, 25);

                brickShapes[r][c].setFilled(true);

                brickShapes[r][c].setColor(
                        new Color(168, 213, 162));

                brickShapes[r][c].setFillColor(
                        new Color(168, 213, 162));

                canvas.add(brickShapes[r][c]);
            }
        }

        // Score
        scoreLabel = new GLabel("Score: 0", 650, 30);
        canvas.add(scoreLabel);
    }

    public void render(Paddle paddle, ball ball,
                       bricks[][] bricks, int score) {

        shekl_paddle.setLocation(
                paddle.getX(), paddle.getY());

        shekl_ball.setLocation(
                ball.getX(), ball.getY());

        for (int r = 0; r < 5; r++) {

            for (int c = 0; c < 8; c++) {

                brickShapes[r][c].setVisible(
                        !bricks[r][c].isDestroyed());
            }
        }

        scoreLabel.setLabel("Score: " + score);
    }
}