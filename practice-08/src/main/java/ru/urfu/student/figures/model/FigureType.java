package ru.urfu.student.figures.model;

// допустимые формы участков и их названия для меню
public enum FigureType {
    RECTANGLE("Прямоугольный участок"),
    CIRCLE("Круглый участок");

    // отображаемое название формы, отдельное от идентификатора enum
    private final String displayName;

    // сохранение отображаемого названия формы
    FigureType(String displayName) {
        this.displayName = displayName;
    }

    // получение названия формы для меню
    public String getDisplayName() {
        return displayName;
    }
}
