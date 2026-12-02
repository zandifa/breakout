 public class cotrollers {

    private final Paddle paddle = new Paddle();
    private final ball ball = new ball();

    private final view canvas;

    private final bricks[][] bricks;

    private int lives = constant_numbers.total_lives;
    private int score = 0;

    private volatile states state = states.READY;

    private volatile boolean movingLeft;
    private volatile boolean movingRight;

    public cotrollers(view canvas, bricks[][] bricks) {

        this.canvas = canvas;
        this.bricks = bricks;

        ball.ballonpaddle(paddle);

        canvas.render(paddle, ball, bricks, score);
    }

    public void tick() {

        movePaddle();

        if (state == states.READY) {

            ball.ballonpaddle(paddle);

        } else if (state == states.RUNNING) {

            ball.move();

            handleWall();

            handlePaddle();

            handleBricks();

            handlebottem();
        }

        canvas.render(paddle, ball, bricks, score);
    }

    public void amade() {

        if (state == states.READY) {

            ball.launch();

            state = states.RUNNING;
        }
    }

    public void setMovingLeft(boolean moving) {
        movingLeft = moving;
    }

    public void setMovingRight(boolean moving) {
        movingRight = moving;
    }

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

    private void handleWall() {

        if (ball.getX() <= 0 && ball.getVx() < 0) {
            ball.reverseX();
        }

        if (ball.getX() + constant_numbers.d_ball
                >= constant_numbers.width && ball.getVx() > 0) {

            ball.reverseX();
        }

        if (ball.getY() <= 0 && ball.getVy() < 0) {
            ball.reverseY();
        }
    }

    private void handlePaddle() {

        boolean movingDown = ball.getVy() > 0;

        boolean overlapsX =
                ball.getX() + constant_numbers.d_ball >= paddle.getX()
                && ball.getX() <= paddle.getX() + paddle.getWidth();

        boolean overlapsY =
                ball.getY() + constant_numbers.d_ball >= paddle.getY()
                && ball.getY() <= paddle.getY() + paddle.getHeight();

        if (movingDown && overlapsX && overlapsY) {
            PaddleBounce();
        }
    }

    private void PaddleBounce() {

        double halfWidth = paddle.getWidth() / 2.0;

        double paddleCenter = paddle.getX() + halfWidth;

        double ballCenter = ball.getX() + ball.getRadius();

        double deltaX = ballCenter - paddleCenter;

        double offset = deltaX / halfWidth;

        offset = Math.max(-1.0, Math.min(1.0, offset));

        double angle = Math.toRadians(
                constant_numbers.bounce_angel_max * offset);

        double speed = Math.hypot(
                ball.getVx(), ball.getVy());

        ball.setVx(speed * Math.sin(angle));

        ball.setVy(-Math.abs(speed * Math.cos(angle)));

        ball.setY(paddle.getY() - constant_numbers.d_ball);
    }

    // Brick collision
    private void handleBricks() {

        for (int r = 0; r < 5; r++) {

            for (int c = 0; c < 8; c++) {

                bricks brick = bricks[r][c];

                if (brick.isDestroyed()) {
                    continue;
                }

                // Ball position and size
                double bx = ball.getX();
                double by = ball.getY();

                double bd = constant_numbers.d_ball;

                // Brick position and size
                double rx = brick.getX();
                double ry = brick.getY();

                double rw = constant_numbers.width_break;
                double rh = constant_numbers.height_break;

                // Overlap in X direction
                double overlapX =
                        Math.min(bx + bd, rx + rw)
                        - Math.max(bx, rx);

                // Overlap in Y direction
                double overlapY =
                        Math.min(by + bd, ry + rh)
                        - Math.max(by, ry);

                // Collision
                if (overlapX > 0 && overlapY > 0) {

                    score += brick.hit();

                    if (overlapX < overlapY) {

                        if (ball.getVx() > 0) {
                            ball.setX(rx - bd);
                        } else {
                            ball.setX(rx + rw);
                        }

                        ball.reverseX();

                    } else {

                        if (ball.getVy() > 0) {
                            ball.setY(ry - bd);
                        } else {
                            ball.setY(ry + rh);
                        }

                        ball.reverseY();
                    }

                    return;
                }
            }
        }
    }

    private void handlebottem() {

        if (ball.getY() + constant_numbers.d_ball
                > constant_numbers.height) {

            lives--;

            if (lives <= 0) {

                state = states.GAME_OVER;

            } else {

                ball.ballonpaddle(paddle);

                state = states.READY;
            }
        }
    }

    public void reset() {

        lives = constant_numbers.total_lives;

        score = 0;

        paddle.reset();

        for (int r = 0; r < 5; r++) {

            for (int c = 0; c < 8; c++) {

                int x = 39 + c * 91;
                int y = 60 + r * 31;

                bricks[r][c] = new bricks(x, y);
            }
        }

        ball.ballonpaddle(paddle);

        state = states.READY;
    }

    public int getLives() {
        return lives;
    }

    public int getScore() {
        return score;
    }

    public states getState() {
        return state;
    }
}