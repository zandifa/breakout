import acm.graphics.*;
import acm.program.GraphicsProgram;

 public class breakout extends GraphicsProgram {

     private GRect shekl_paddle;
     private Paddle paddle;
     public void init() {
         window();
         sakht_paddle();
     }
     private void window() {

         setSize(constant_numbers.width, constant_numbers.height);
     }
     private void sakht_paddle(){
         paddle=new Paddle();
         shekl_paddle=new GRect(paddle.getX(),paddle.getY(),constant_numbers.paddle_width,constant_numbers.paddle_height);
         shekl_paddle.setFilled(true);
         add(shekl_paddle);
     }

     public static void main(String[] args){
         new breakout().start(args);
     }
 }