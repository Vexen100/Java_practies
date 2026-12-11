package ru.urfu.student.figures.model;

import ru.urfu.student.figures.exception.InvalidAreaException;

public record FigureResult(FigureType type, String description, double area)
        implements Comparable<FigureResult> {
    public FigureResult {
        if (type == null || description == null || description.isBlank()) {
            throw new IllegalArgumentException("Не указаны данные фигуры.");
        }
        if (!Double.isFinite(area) || area <= 0) {
            throw new InvalidAreaException("Площадь вне допустимого диапазона.");
        }
    }

    public static FigureResult fromFigure(Figure figure) {
        return new FigureResult(figure.getType(), figure.toString(), figure.getArea());
    }

    @Override
    public int compareTo(FigureResult other) {
        return Double.compare(area, other.area);
    }
}
