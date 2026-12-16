public abstract class Figure implements Comparable<Figure> {
    public abstract double getArea();

    static void validateArea(double area) {
        if (!Double.isFinite(area) || area <= 0) {
            throw new IllegalArgumentException("Площадь вне допустимого диапазона.");
        }
    }

    public abstract FigureType getType();

    @Override
    public int compareTo(Figure other) {
        return Double.compare(getArea(), other.getArea());
    }
}
