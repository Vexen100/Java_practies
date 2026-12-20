package ru.urfu.student.figures.exception;

// проверяемое исключение при обращении к пустой истории
public class EmptyHistoryException extends Exception {
    private static final long serialVersionUID = 1L;

    // передача текста ошибки базовому классу исключений
    public EmptyHistoryException(String message) {
        super(message);
    }
}
