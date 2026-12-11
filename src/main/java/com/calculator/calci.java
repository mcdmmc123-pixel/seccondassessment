package com.calculator;

public class calci {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {
        calci c = new calci();

        System.out.println(c.add(10, 5));
        System.out.println(c.subtract(10, 5));
        System.out.println(c.multiply(10, 5));
        System.out.println(c.divide(10, 5));
    }
}