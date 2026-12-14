package ru.urfu.student.figures.model;

import ru.urfu.student.figures.exception.InvalidAreaException;

public class Circle extends Figure {
    private final double radius;
    private final double area;

    public Circle(double radius) {
        if (!Double.isFinite(radius) || radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным числом.");
        }
        this.radius = radius;
        area = Math.PI * radius * radius;
        if (!Double.isFinite(area) || area <= 0) {
            throw new InvalidAreaException("Площадь вне допустимого диапазона.");
        }
    }

    @Override
    public FigureType getType() {
        return FigureType.CIRCLE;
    }

    @Override
    public double getArea() {
        return area;
    }

    @Override
    public String toString() {
        return "Круглый участок (радиус " + radius + " м)";
    }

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

    @Override
    public int hashCode() {
        return Double.hashCode(radius);
    }
}
