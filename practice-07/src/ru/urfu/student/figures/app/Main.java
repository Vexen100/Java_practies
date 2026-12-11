package ru.urfu.student.figures.app;

import ru.urfu.student.figures.service.CalculationHistory;
import ru.urfu.student.figures.service.FigureService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsoleInput input = new ConsoleInput(scanner);
        FigureService service = new FigureService();
        CalculationHistory history = new CalculationHistory();
        ConsoleMenu menu = new ConsoleMenu(input, service, history);
        menu.run();
    }
}
