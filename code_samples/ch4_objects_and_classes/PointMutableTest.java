package ch4_objects_and_classes;

import java.util.Date;

public class PointMutableTest {
    void main() {
        PointMutable p = new PointMutable(3, 4, new Date());
        IO.println("X cordinate: " + p.x());
        IO.println("Y cordinate: " + p.y());
        IO.println("When: " + p.when());

        p.when().setTime(0); // Mutating the Date object inside the record
        IO.println("When after mutation: " + p.when());
    }
}
