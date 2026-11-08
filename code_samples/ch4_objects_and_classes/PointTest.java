package ch4_objects_and_classes;

public class PointTest {
    void main() {
        Point p = new Point(3, 4);
        System.out.println("X cordinate: " + p.x());
        System.out.println("Y cordinate: " + p.y());

        IO.println("Distance from origin: " + p.distanceFromOrigin());
    }
}
