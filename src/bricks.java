 public class bricks {

    private int x;
    private int y;
    private boolean destroyed;

    public bricks (int x, int y) {
        this.x = x;
        this.y = y;
        destroyed = false;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public int hit() {
        if (!destroyed) {
            destroyed = true;
            return constant_numbers.point_hit;
        }

        return 0;
    }
}
