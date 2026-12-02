import acm.graphics.GCanvas;
import acm.graphics.GRect;
import acm.graphics.GOval;
import java.awt.Color;

public class view {
    private final GRect shekl_paddle;

    private final GOval shekl_ball;
    public view(GCanvas canvas){
        shekl_paddle = new GRect(constant_numbers.paddle_width, constant_numbers.paddle_height);
        shekl_ball = new GOval(constant_numbers.d_ball,constant_numbers.d_ball);
        shekl_ball.setColor(Color.pink );
        shekl_ball.setFilled(true);
        canvas.add(shekl_ball);
        canvas.add(shekl_paddle);

    }
    public void render(Paddle paddle,ball ball){
        shekl_paddle.setLocation(paddle.getX(), paddle.getY());
        shekl_ball.setLocation(ball.getX(),ball.getY())  ;
    }


}
