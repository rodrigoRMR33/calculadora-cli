package com.calc.exceptions;

public class ZeroDivisionException extends RuntimeException {

    public ZeroDivisionException() {
        super("Erro: Divisão por zero não é permitida.");
    }
}