package br.com.dio.dao.expection;

public class EmptyStorageExpection extends RuntimeException{
    public EmptyStorageExpection(String message) {
        super(message);
    }
}
