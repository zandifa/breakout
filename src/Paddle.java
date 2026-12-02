public class Paddle {
    private  static int x_left_paddle = constant_numbers.x_start_paddle;
    public void moveLeft(){
        x_left_paddle -= constant_numbers.speed_paddle;
        if (x_left_paddle<constant_numbers.x_min) {//برای رد نشدن پدل از چپ
            x_left_paddle=constant_numbers.x_min;
        }
    }
    public void moveRight(){//برای رد نشدن پدل از راست
        x_left_paddle += constant_numbers.speed_paddle;
        if(x_left_paddle>constant_numbers.x_max){
            x_left_paddle=constant_numbers.x_max;
        }
    }

    public  static int getX () {
        return x_left_paddle;
    }
    public static int getY(){
        return  constant_numbers.Y_top_paddle;//ثابت
    }
    public static int getWidth(){
        return constant_numbers.paddle_width;

    }
    public int getHeight(){
        return constant_numbers.paddle_height;
    }
    public void reset() {
        x_left_paddle = constant_numbers.x_start_paddle;
    }
}

