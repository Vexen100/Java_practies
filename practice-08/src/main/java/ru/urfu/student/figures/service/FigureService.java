package ru.urfu.student.figures.service;

import ru.urfu.student.figures.exception.InvalidAreaException;
import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureResult;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Хранит участки одного расчёта, суммирует и сортирует площади.
public class FigureService {
    // Динамический список: число участков заранее неизвестно.
    private final List<Figure> figures = new ArrayList<>();
    private double total;

    // Проверяет фигуру, добавляет её и обновляет общую площадь.
    public void add(Figure figure) {
        if (figure == null) {
            throw new IllegalArgumentException("Невозможно добавить участок.");
        }
        // Проверяем сумму до изменения состояния расчёта.
        double updatedTotal = total + figure.getArea();
        if (!Double.isFinite(updatedTotal)) {
            throw new InvalidAreaException("Общая площадь слишком велика.");
        }
        figures.add(figure);
        total = updatedTotal;
    }

    // Возвращает количество добавленных участков без отдельного счётчика.
    public int getCount() {
        return figures.size();
    }

    // Возвращает общую площадь текущего расчёта.
    public double getTotal() {
        return total;
    }

    // Преобразует фигуры в записи истории в порядке добавления.
    public List<FigureResult> toResults() {
        List<FigureResult> results = new ArrayList<>();
        for (Figure figure : figures) {
            results.add(FigureResult.fromFigure(figure));
        }
        return results;
    }

    // Возвращает отсортированную копию списка, не меняя исходный порядок.
    public List<Figure> sortedFigures() {
        // Сортируем копию, сохраняя порядок добавления для истории.
        List<Figure> sorted = new ArrayList<>(figures);
        Collections.sort(sorted);
        return sorted;
    }
}
