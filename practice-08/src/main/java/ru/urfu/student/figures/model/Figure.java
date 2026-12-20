package ru.urfu.student.figures.model;

import ru.urfu.student.figures.exception.InvalidAreaException;

// общий тип участков, контракт для расчёта площади и общие правила
public abstract class Figure implements Comparable<Figure> {
    // получение площади участка
    public abstract double getArea();

    // проверка положительной конечной площади
    static void validateArea(double area) {
        if (!Double.isFinite(area) || area <= 0) {
            throw new InvalidAreaException("Площадь вне допустимого диапазона.");
        }
    }

    // получение формы участка из enum
    public abstract FigureType getType();

    // сравнение объектов по площади для стандартной сортировки
    @Override
    public int compareTo(Figure other) {
        return Double.compare(getArea(), other.getArea());
    }
}
