package ch4_objects_and_classes;

public class RangeTest {
    void main() {
        Range range = new Range(1, 10);
        IO.println(range); // prints "Range[from=1, to=10]"

        Range invalidRange = new Range(10, 1); // throws IllegalArgumentException
    }
}
