package ru.urfu.student.figures.model;

public abstract class Figure implements Comparable<Figure> {
    public abstract double getArea();

    public abstract FigureType getType();

    @Override
    public int compareTo(Figure other) {
        return Double.compare(getArea(), other.getArea());
    }
}
