// общий тип участков, контракт для расчёта площади и общие правила
public abstract class Figure {
    // получение площади участка
    public abstract double getArea();

    // проверка положительной конечной площади
    static void validateArea(double area) {
        if (!Double.isFinite(area) || area <= 0) {
            throw new IllegalArgumentException("Площадь вне допустимого диапазона.");
        }
    }
}
