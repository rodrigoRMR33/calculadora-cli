package com.calc;

import com.calc.exceptions.ZeroDivisionException;

public class Calc {

    public double add(double a,double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ZeroDivisionException();
        }
        return a / b;
    }
}