package ru.urfu.student.figures.model;

// Круглый участок, задаваемый радиусом в метрах.
public final class Circle extends Figure {
    // Размеры участка задаются при создании и больше не меняются.
    private final double radius;
    private final double area;

    // Проверяет радиус и создаёт корректный круглый участок.
    public Circle(double radius) {
        if (!Double.isFinite(radius) || radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным числом.");
        }
        this.radius = radius;
        area = Math.PI * radius * radius;
        validateArea(area);
    }

    // Возвращает форму участка из перечисления.
    @Override
    public FigureType getType() {
        return FigureType.CIRCLE;
    }

    // Возвращает площадь участка.
    @Override
    public double getArea() {
        return area;
    }

    // Формирует строковое описание объекта.
    @Override
    public String toString() {
        return "Круглый участок (радиус " + radius + " м)";
    }

    // Сравнивает объекты по типу и их параметрам.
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

    // Вычисляет хеш-код по тем же параметрам, что и equals().
    @Override
    public int hashCode() {
        return Double.hashCode(radius);
    }
}
