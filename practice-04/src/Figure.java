// Общий тип участков: задаёт вычисление площади и общие правила.
public abstract class Figure {
    // Возвращает площадь участка.
    public abstract double getArea();

    // Проверяет, что площадь положительна и конечна.
    static void validateArea(double area) {
        if (!Double.isFinite(area) || area <= 0) {
            throw new IllegalArgumentException("Площадь вне допустимого диапазона.");
        }
    }
}
