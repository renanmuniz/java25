package ch4_objects_and_classes;

public record Range(int from, int to) {
    public Range {
        if (from > to) {
            throw new IllegalArgumentException("from must be less than or equal to to");
        }
    }
}
