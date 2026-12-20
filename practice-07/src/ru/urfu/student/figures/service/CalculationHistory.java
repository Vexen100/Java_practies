package ru.urfu.student.figures.service;

import ru.urfu.student.figures.exception.EmptyHistoryException;
import ru.urfu.student.figures.model.FigureResult;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Хранит результаты завершённых расчётов и выдаёт их по площади.
public class CalculationHistory {
    private final List<FigureResult> results = new ArrayList<>();

    // Добавляет новые результаты в историю текущего запуска.
    public void add(List<FigureResult> newResults) {
        results.addAll(newResults);
    }

    // Возвращает отсортированную копию истории или исключение, если она пуста.
    public List<FigureResult> sortedResults() throws EmptyHistoryException {
        if (results.isEmpty()) {
            throw new EmptyHistoryException("История расчетов пуста.");
        }
        List<FigureResult> sorted = new ArrayList<>(results);
        Collections.sort(sorted);
        return sorted;
    }
}
