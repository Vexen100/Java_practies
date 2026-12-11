package ru.urfu.student.figures.service;

import ru.urfu.student.figures.exception.EmptyHistoryException;
import ru.urfu.student.figures.model.FigureResult;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CalculationHistory {
    private final List<FigureResult> results = new ArrayList<>();

    public void add(List<FigureResult> newResults) {
        results.addAll(newResults);
    }

    public List<FigureResult> sortedResults() throws EmptyHistoryException {
        if (results.isEmpty()) {
            throw new EmptyHistoryException("История расчетов пуста.");
        }
        List<FigureResult> sorted = new ArrayList<>(results);
        Collections.sort(sorted);
        return sorted;
    }
}
