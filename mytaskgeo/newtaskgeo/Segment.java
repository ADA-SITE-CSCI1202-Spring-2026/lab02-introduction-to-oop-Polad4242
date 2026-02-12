package newtaskgeo;
public class Segment {

    private Point p1;
    private Point p2;

    public Segment(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public Point getP1() {
        return p1;
    }

    public void setP1(Point p1) {
        this.p1 = p1;
    }

    public Point getP2() {
        return p2;
    }

    public void setP2(Point p2) {
        this.p2 = p2;
    }

    public double length() {
        return p1.distance(p2);
    }

    public Point midpoint() {
        double mx = (p1.getX() + p2.getX()) / 2.0;
        double my = (p1.getY() + p2.getY()) / 2.0;
        return new Point(mx, my);
    }

    @Override
    public String toString() {
        return "Segment[p1=" + p1 + ", p2=" + p2 + "]";
    }
}
