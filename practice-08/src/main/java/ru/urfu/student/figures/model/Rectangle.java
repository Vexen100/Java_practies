package ru.urfu.student.figures.model;

// прямоугольный участок с длиной и шириной в метрах
public final class Rectangle extends Figure {
    // неизменяемые размеры участка, заданные при создании
    private final double length;
    private final double width;
    private final double area;

    // проверка сторон и создание прямоугольного участка
    public Rectangle(double length, double width) {
        if (!Double.isFinite(length) || !Double.isFinite(width)
                || length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Стороны должны быть положительными числами.");
        }
        this.length = length;
        this.width = width;
        area = length * width;
        validateArea(area);
    }

    // получение формы участка из enum
    @Override
    public FigureType getType() {
        return FigureType.RECTANGLE;
    }

    // получение площади участка
    @Override
    public double getArea() {
        return area;
    }

    // формирование строкового описания объекта
    @Override
    public String toString() {
        return "Прямоугольный участок (" + length + " × " + width + " м)";
    }

    // сравнение объектов по типу и параметрам
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Rectangle other = (Rectangle) obj;
        return Double.compare(length, other.length) == 0
                && Double.compare(width, other.width) == 0;
    }

    // вычисление хеш-кода по тем же параметрам, что и equals()
    @Override
    public int hashCode() {
        return 31 * Double.hashCode(length) + Double.hashCode(width);
    }
}
