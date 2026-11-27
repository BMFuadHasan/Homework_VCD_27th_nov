package Task1;

public class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public double distanceFromOrigin() {
        return Math.hypot(x, y);
    }

    public void translate(int dx, int dy) {
        x += dx;
        y += dy;
    }

    @Override
    public String toString() {
        return "[" + x + ";" + y + "]";
    }

    public double distance(Point p) {
        return Math.hypot((double) x - p.x, (double) y - p.y);
    }

    public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
