public class Paddle {

    public static final int paddle_width = 100;
    public static final int paddle_height = 15;
    private static final int Y_top_paddle = 545;//چون از یالا سمت چپ مختصات شزوع میشه ثسمت پایینی پدل محتضاتش ۵۶۰ بالاشم که ۵۴۵
    private static int x_start_paddle =110; //نقطه شروع پدل برای
    private static final int x_min = 0;
    private static final int x_max=700;
    private static final int speed = 8;

    public void moveleft(){
        x_start_paddle -= speed;
        if (x_start_paddle<x_min) {//برای رد نشدن پدل از چپ
            x_start_paddle=x_min;
        }
    }
    public void moveright(){//برای رد نشدن پدل از راست
        x_start_paddle += speed;
        if(x_start_paddle>x_max){
            x_start_paddle=x_max;
        }
    }

    public static int getX () {
        return x_start_paddle;
    }
    public static int getY(){
        return  Y_top_paddle;//ثابت
    }
}