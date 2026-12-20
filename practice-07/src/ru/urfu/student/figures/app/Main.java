package ru.urfu.student.figures.app;

import ru.urfu.student.figures.service.CalculationHistory;

import java.util.Scanner;

// Точка входа калькулятора площадей участков.
public class Main {
    // Создаёт компоненты приложения и запускает консольное меню.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsoleInput input = new ConsoleInput(scanner);
        CalculationHistory history = new CalculationHistory();
        ConsoleMenu menu = new ConsoleMenu(input, history);
        menu.run();
    }
}
