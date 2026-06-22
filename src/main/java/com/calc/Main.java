package com.calc;

import com.calc.exceptions.ZeroDivisionException;
import java.util.Scanner;

/**
 * Projeto de Calculadora em Java
 */
public class Main {
    public static void main(String[] args) {

        Calc calc = new Calc();
        Log log = new Log();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Calculadora ===");
            System.out.println("1. Adição");
            System.out.println("2. Subtração");
            System.out.println("3. Multiplicação");
            System.out.println("4. Divisão");
            System.out.println("5. Histórico de Operações");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int choice = scanner.nextInt();
            if (choice == 0) {
                break;
            }

            if (choice == 5) {
                log.showHistory();
                continue;
            }

            System.out.print("Digite o primeiro número: ");
            double num1 = scanner.nextDouble();
            System.out.print("Digite o segundo número: ");
            double num2 = scanner.nextDouble();

            try {
                double result;
                String operation;

                switch (choice) {
                    case 1:
                        result = calc.add(num1, num2);
                        operation = "Adição";
                        break;
                    case 2:
                        result = calc.subtract(num1, num2);
                        operation = "Subtração";
                        break;
                    case 3:
                        result = calc.multiply(num1, num2);
                        operation = "Multiplicação";
                        break;
                    case 4:
                        result = calc.divide(num1, num2);
                        operation = "Divisão";
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        continue;
                }

                String logEntry = String.format("%s: %.2f e %.2f => Resultado: %.2f", operation, num1, num2, result);
                log.register(logEntry);
                System.out.println(logEntry);

            } catch (ZeroDivisionException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Calculadora encerrada.");
    }
}
