 public class ball{
    private  double x_ball;
    private double y_ball;
    private double Vy;
    private double Vx;
    public void ballonpaddle(Paddle paddle){
        Vx = 0;
        Vy = 0;

        x_ball = Paddle.getX()+(Paddle.getWidth()-constant_numbers.d_ball)/2.0;
        y_ball = Paddle.getY()-constant_numbers.d_ball;


    }

     public void launch() {
         double angle = Math.toRadians(
                 (Math.random() * 2 - 1) * constant_numbers.launch_angle_max);
         Vx = constant_numbers.ball_speed_ini * Math.sin(angle);
         Vy = -constant_numbers.ball_speed_ini * Math.cos(angle);

    }

    public void move() {
        x_ball = x_ball+ Vx;
        y_ball = y_ball+Vy;
    }

    public void reverseX() {
        Vx = -Vx;
    }
    public void reverseY() {
        Vy = -Vy;
    }
     public double getRadius() {
         return constant_numbers.d_ball / 2.0;
     }
    public void setVx(double vx) { this.Vx = vx; }
    public void setVy(double vy) { this.Vy = vy; }
    public void setY(double y) { this.y_ball = y; }


    public double getX() { return x_ball; }
    public double getY() { return y_ball; }
    public double getVx() { return Vx; }
    public double getVy() { return Vy; }
    public  void setX(double x){
        x_ball = x;
    }


}