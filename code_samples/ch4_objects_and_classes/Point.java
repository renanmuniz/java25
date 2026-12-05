package ch4_objects_and_classes;

public record Point(double x, double y) {
    //private double z; // ERROR: Instance field is not allowed in records
    Point() {
        this(-1, -1);
    }

    double distanceFromOrigin() {
        return Math.hypot(x, y);
    }
}
