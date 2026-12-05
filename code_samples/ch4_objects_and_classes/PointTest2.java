package ch4_objects_and_classes;

public class PointTest2 {
    void main() {
        Point p = new Point();
        System.out.println("X cordinate: " + p.x());
        System.out.println("Y cordinate: " + p.y());

        IO.println("Distance from origin: " + p.distanceFromOrigin());
    }
}
