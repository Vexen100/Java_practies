package ru.urfu.student.figures.exception;

// Проверяемое исключение при обращении к пустой истории.
public class EmptyHistoryException extends Exception {
    private static final long serialVersionUID = 1L;

    // Передаёт текст ошибки базовому классу исключений.
    public EmptyHistoryException(String message) {
        super(message);
    }
}
