package lt.vcd;

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(5, 3);
        System.out.println("Start: " + p1);
        System.out.println("From (0,0): " + p1.distanceFromOrigin());

        p1.translate(2, 1);
        System.out.println("Moved (2,1): " + p1);

        Point p2 = new Point(10, 8);
        System.out.println("Distance p1->p2: " + p1.distance(p2));

        p1.setLocation(1, 1);
        System.out.println("New location: " + p1);

        Line l1 = new Line();
        Line l2 = new Line(p1, p2);
        System.out.println(l1 + ", length = " + l1.getLength());
        System.out.println(l2 + ", length = " + l2.getLength());
    }
}
