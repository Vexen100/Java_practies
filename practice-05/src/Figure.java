public abstract class Figure implements Comparable<Figure> {
    public abstract double getArea();

    @Override
    public int compareTo(Figure other) {
        return Double.compare(getArea(), other.getArea());
    }
}
