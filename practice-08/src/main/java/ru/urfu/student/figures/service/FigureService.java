package ru.urfu.student.figures.service;

import ru.urfu.student.figures.exception.InvalidAreaException;
import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureResult;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// хранение участков одного расчёта, суммирование и сортировка площадей
public class FigureService {
    // динамический список для неизвестного количества участков
    private final List<Figure> figures = new ArrayList<>();
    private double total;

    // проверка и добавление фигуры, обновление общей площади
    public void add(Figure figure) {
        if (figure == null) {
            throw new IllegalArgumentException("Невозможно добавить участок.");
        }
        // проверка суммы до изменения состояния расчёта
        double updatedTotal = total + figure.getArea();
        if (!Double.isFinite(updatedTotal)) {
            throw new InvalidAreaException("Общая площадь слишком велика.");
        }
        figures.add(figure);
        total = updatedTotal;
    }

    // получение количества участков через size()
    public int getCount() {
        return figures.size();
    }

    // получение общей площади текущего расчёта
    public double getTotal() {
        return total;
    }

    // преобразование фигур в записи истории в порядке добавления
    public List<FigureResult> toResults() {
        List<FigureResult> results = new ArrayList<>(figures.size());
        for (Figure figure : figures) {
            results.add(FigureResult.fromFigure(figure));
        }
        return results;
    }

    // получение отсортированного списка без изменения исходного
    public List<Figure> sortedFigures() {
        // сортировка копии, сохранение порядка добавления для истории
        List<Figure> sorted = new ArrayList<>(figures);
        Collections.sort(sorted);
        return sorted;
    }
}
