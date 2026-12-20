package ru.urfu.student.figures.model;

// Допустимые формы участков и их названия для меню.
public enum FigureType {
    RECTANGLE("Прямоугольный участок"),
    CIRCLE("Круглый участок");

    // Отображаемое название отличается от идентификатора enum.
    private final String name;

    FigureType(String name) {
        this.name = name;
    }

    // Возвращает название формы для меню.
    public String getName() {
        return name;
    }
}
