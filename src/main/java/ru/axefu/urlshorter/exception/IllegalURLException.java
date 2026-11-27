package ru.axefu.urlshorter.exception;

public class IllegalURLException extends RuntimeException {
    public IllegalURLException(String url) {
        super("Url not correct: " + url);
    }
}
