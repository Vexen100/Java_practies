package ru.urfu.student.figures.exception;

public class EmptyHistoryException extends Exception {
    private static final long serialVersionUID = 1L;

    public EmptyHistoryException(String message) {
        super(message);
    }
}
