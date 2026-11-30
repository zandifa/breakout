import acm.graphics.*;
import acm.program.GraphicsProgram;

 public class breakout extends GraphicsProgram {
     public void init() {
         window();
     }
     private void window() {


         setSize(800, 600);
     }
     public static void main(String[] args){
         new breakout().start(args);
     }
 }