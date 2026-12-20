// Общий тип участков: задаёт вычисление площади и общие правила.
public abstract class Figure implements Comparable<Figure> {
    // Возвращает площадь участка.
    public abstract double getArea();

    // Проверяет, что площадь положительна и конечна.
    static void validateArea(double area) {
        if (!Double.isFinite(area) || area <= 0) {
            throw new IllegalArgumentException("Площадь вне допустимого диапазона.");
        }
    }

    // Сравнивает объекты по площади для стандартной сортировки.
    @Override
    public int compareTo(Figure other) {
        return Double.compare(getArea(), other.getArea());
    }
}
