public class cotrollers {

    private final Paddle paddle = new Paddle();
    private final ball ball = new ball();
    private final view canvas;
    private int lives = constant_numbers.total_lives;
    private volatile states state = states.READY;
    private volatile boolean movingLeft;
    private volatile boolean movingRight;

    public cotrollers(view canvas) {
        this.canvas = canvas;
        ball.ballonpaddle(paddle);
        canvas.render(paddle, ball);
    }

    public void tick() {
        movePaddle();
        if (state == states.READY) {
            ball.ballonpaddle(paddle);
        } else if (state == states.RUNNING) {
            ball.move();
            handleWall ();
            handlePaddle ();
            handlebottem();
        }
        canvas.render(paddle, ball);
    }

    public void amade() {
        if (state == states.READY) {
            ball.launch();
            state = states.RUNNING;
        }
    }

    public void setMovingLeft(boolean moving) { movingLeft = moving; }
    public void setMovingRight(boolean moving) { movingRight = moving; }

    private void movePaddle() {
        if (state != states.READY && state != states.RUNNING) {
            return;
        }
        if (movingLeft) {
            paddle.moveLeft();
        }
        if (movingRight) {
            paddle.moveRight();
        }
    }

    private void handleWall () {
        if (ball.getX() <= 0 && ball.getVx() < 0) {
            ball.reverseX();
        }
        if (ball.getX() + constant_numbers.d_ball >= constant_numbers.width
                && ball.getVx() > 0) {
            ball.reverseX();
        }
        if (ball.getY() <= 0 && ball.getVy() < 0) {
            ball.reverseY();
        }
    }

    private void handlePaddle () {
        boolean movingDown = ball.getVy() > 0;
        boolean overlapsX = ball.getX() + constant_numbers.d_ball >= paddle.getX()
                && ball.getX() <= paddle.getX() + paddle.getWidth();
        boolean overlapsY = ball.getY() + constant_numbers.d_ball >= paddle.getY()
                && ball.getY() <= paddle.getY() + paddle.getHeight();
        if (movingDown && overlapsX && overlapsY) {
             PaddleBounce();
        }
    }

    private void  PaddleBounce() {
        double halfWidth = paddle.getWidth() / 2.0;
        double paddleCenter = paddle.getX() + halfWidth;
        double ballCenter = ball.getX() + ball.getRadius();

        double deltaX = ballCenter - paddleCenter;
        double offset = deltaX / halfWidth;
        offset = Math.max(-1.0, Math.min(1.0, offset));

        double angle = Math.toRadians(constant_numbers.bounce_angel_max * offset);
        double speed = Math.hypot(ball.getVx(), ball.getVy());

        ball.setVx(speed * Math.sin(angle));
        ball.setVy(-Math.abs(speed * Math.cos(angle)));

        ball.setY(paddle.getY() - constant_numbers.d_ball);   // جلوگیری از گیر کردن
    }
     private void handlebottem () {
    if (ball.getY() + constant_numbers.d_ball > constant_numbers.height) {
        lives--;
        if (lives <= 0) {
            state = states.GAME_OVER;
        } else {
            ball.ballonpaddle(paddle);
            state = states.READY;
        }
    }
}

public void reset() {      //R
    lives = constant_numbers.total_lives;
    paddle.reset();
    ball.ballonpaddle(paddle);
    state = states.READY;
}

public int getLives() { return lives; }
public states getState() { return state; }
}