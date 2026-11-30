import acm.graphics.*;
import acm.program.GraphicsProgram;

 public class breakout extends GraphicsProgram {
     private static final int width = 800;
     private static final int height = 600;
     private GRect shekl_paddle;
     private Paddle paddle;
     public void init() {
         window();
         sakht_paddle();
     }
     private void window() {

         setSize(width, height);
     }
     private void sakht_paddle(){
         paddle=new Paddle();
         shekl_paddle=new GRect(paddle.getX(),paddle.getY(),paddle.paddle_width,paddle.paddle_height);
         shekl_paddle.setFilled(true);
         add(shekl_paddle);
     }

     public static void main(String[] args){
         new breakout().start(args);
     }
 }