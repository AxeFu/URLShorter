package ru.axefu.urlshorter.exception;

public class IllegalUrlException extends RuntimeException {

    public IllegalUrlException(String url) {
        super("Is not a URL: " + url);
    }

}
