package ru.urfu.student.figures.model;

public enum FigureType {
    RECTANGLE("Прямоугольный участок"),
    CIRCLE("Круглый участок");

    private final String name;

    FigureType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
