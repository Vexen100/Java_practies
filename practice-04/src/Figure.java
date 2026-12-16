public abstract class Figure {
    public abstract double getArea();

    static void validateArea(double area) {
        if (!Double.isFinite(area) || area <= 0) {
            throw new IllegalArgumentException("Площадь вне допустимого диапазона.");
        }
    }
}
