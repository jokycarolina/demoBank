package com.bank.demo.exceptions;

public class DuplicateBankException extends RuntimeException {
    public DuplicateBankException(String message) {
        super(message);
    }
}
