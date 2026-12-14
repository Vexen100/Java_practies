package ru.urfu.student.figures.model;

import ru.urfu.student.figures.exception.InvalidAreaException;

public class Rectangle extends Figure {
    private final double width;
    private final double height;
    private final double area;

    public Rectangle(double width, double height) {
        if (!Double.isFinite(width) || !Double.isFinite(height)
                || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Стороны должны быть положительными числами.");
        }
        this.width = width;
        this.height = height;
        area = width * height;
        if (!Double.isFinite(area) || area <= 0) {
            throw new InvalidAreaException("Площадь вне допустимого диапазона.");
        }
    }

    @Override
    public FigureType getType() {
        return FigureType.RECTANGLE;
    }

    @Override
    public double getArea() {
        return area;
    }

    @Override
    public String toString() {
        return "Прямоугольный участок (" + width + " × " + height + " м)";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Rectangle other = (Rectangle) obj;
        return Double.compare(width, other.width) == 0
                && Double.compare(height, other.height) == 0;
    }

    @Override
    public int hashCode() {
        return 31 * Double.hashCode(width) + Double.hashCode(height);
    }
}
