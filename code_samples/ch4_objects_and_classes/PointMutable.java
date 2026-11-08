package ch4_objects_and_classes;

import java.util.Date;

public record PointMutable(double x, double y, Date when) {
    double distanceFromOrigin() {
        return Math.hypot(x, y);
    }
}
