package br.com.dio.dao.expection;

public class CustomExpection   extends RuntimeException {
    public CustomExpection(String message, Throwable cause) {
        super(message, cause);
    }
}
