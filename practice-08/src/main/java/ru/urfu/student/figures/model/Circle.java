package ru.urfu.student.figures.model;

// круглый участок, задаваемый радиусом в метрах
public final class Circle extends Figure {
    // неизменяемые размеры участка, заданные при создании
    private final double radius;

    // проверка радиуса и создание круглого участка
    public Circle(double radius) {
        if (!Double.isFinite(radius) || radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным числом.");
        }
        this.radius = radius;
        validateArea(getArea());
    }

    // получение формы участка из enum
    @Override
    public FigureType getType() {
        return FigureType.CIRCLE;
    }

    // получение площади участка
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // формирование строкового описания объекта
    @Override
    public String toString() {
        return "Круглый участок (радиус " + radius + " м)";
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
        Circle other = (Circle) obj;
        return Double.compare(radius, other.radius) == 0;
    }

    // вычисление хеш-кода по тем же параметрам, что и equals()
    @Override
    public int hashCode() {
        return Double.hashCode(radius);
    }
}
