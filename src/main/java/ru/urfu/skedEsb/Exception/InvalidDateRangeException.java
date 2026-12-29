package ru.urfu.skedEsb.Exception;

public class InvalidDateRangeException extends IllegalArgumentException {

    public InvalidDateRangeException() {
        super("Дата начала не может быть позже даты окончания");
    }
}

