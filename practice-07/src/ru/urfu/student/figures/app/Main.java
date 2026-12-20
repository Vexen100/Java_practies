package ru.urfu.student.figures.app;

import ru.urfu.student.figures.service.CalculationHistory;

import java.util.Scanner;

// точка входа калькулятора площадей участков
public class Main {
    // создание компонентов приложения и запуск консольного меню
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsoleInput input = new ConsoleInput(scanner);
        CalculationHistory history = new CalculationHistory();
        ConsoleMenu menu = new ConsoleMenu(input, history);
        menu.run();
    }
}
