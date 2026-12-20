package ru.urfu.student.figures.app;

import ru.urfu.student.figures.service.CalculationHistory;
import ru.urfu.student.figures.storage.CsvHistoryStorage;

import java.io.IOException;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;

// точка входа калькулятора площадей участков
public class Main {
    // создание компонентов приложения и запуск консольного меню
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsoleInput input = new ConsoleInput(scanner);
        CsvHistoryStorage storage = new CsvHistoryStorage(Path.of("history.csv"));
        try {
            CalculationHistory history = new CalculationHistory(storage);
            ConsoleMenu menu = new ConsoleMenu(input, history);
            menu.run();
        } catch (NoSuchElementException e) {
            System.out.println("Ввод завершен.");
        } catch (IOException e) {
            System.out.println("Ошибка чтения истории: " + e.getMessage());
        }
    }
}
