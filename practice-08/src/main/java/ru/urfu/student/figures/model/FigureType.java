package ru.urfu.student.figures.model;

// допустимые формы участков и их названия для меню
public enum FigureType {
    RECTANGLE("Прямоугольный участок"),
    CIRCLE("Круглый участок");

    // отображаемое название формы, отдельное от идентификатора enum
    private final String name;

    FigureType(String name) {
        this.name = name;
    }

    // получение названия формы для меню
    public String getName() {
        return name;
    }
}
