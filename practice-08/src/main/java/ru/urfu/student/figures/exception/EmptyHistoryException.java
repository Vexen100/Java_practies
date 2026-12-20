package ru.urfu.student.figures.exception;

// проверяемое исключение при обращении к пустой истории
public class EmptyHistoryException extends Exception {
    // передача текста ошибки базовому классу исключений
    public EmptyHistoryException(String message) {
        super(message);
    }
}
