package com.example.demo3;

import java.util.Scanner;

public class Task2_TypeConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите сообщение/значение:");
        String input = scanner.nextLine();

        System.out.println("В какой тип преобразовать? (byte, short, int, long, float, double, boolean, char):");
        String target = scanner.nextLine().trim().toLowerCase();

        convert(input, target);
        scanner.close();
    }

    private static void convert(String input, String target) {
        try {
            switch (target) {
                case "byte":
                    System.out.println("Результат: " + parseIntegral(input, Byte.MIN_VALUE, Byte.MAX_VALUE, "byte"));
                    break;
                case "short":
                    System.out.println("Результат: " + parseIntegral(input, Short.MIN_VALUE, Short.MAX_VALUE, "short"));
                    break;
                case "int":
                    System.out.println("Результат: " + parseIntegral(input, Integer.MIN_VALUE, Integer.MAX_VALUE, "int"));
                    break;
                case "long":
                    System.out.println("Результат: " + Long.parseLong(input.trim()));
                    break;
                case "float":
                    System.out.println("Результат: " + Float.parseFloat(input.trim()));
                    break;
                case "double":
                    System.out.println("Результат: " + Double.parseDouble(input.trim()));
                    break;
                case "boolean":
                    String t = input.trim().toLowerCase();
                    if (t.equals("true") || t.equals("false")) {
                        System.out.println("Результат: " + Boolean.parseBoolean(t));
                    } else {
                        System.out.println("Невозможно: boolean принимает только true или false");
                    }
                    break;
                case "char":
                    if (input.length() == 1) {
                        System.out.println("Результат: '" + input.charAt(0) + "'");
                    } else {
                        System.out.println("Невозможно: для char нужен ровно 1 символ (сейчас " + input.length() + ")");
                    }
                    break;
                default:
                    System.out.println("Неизвестный целевой тип: " + target);
            }
        } catch (NumberFormatException e) {
            System.out.println("Невозможно: '" + input + "' не является корректным числом для типа " + target
                    + " (" + e.getMessage() + ")");
        }
    }
    private static long parseIntegral(String input, long min, long max, String typeName) {
        long value = Long.parseLong(input.trim());
        if (value < min || value > max) {
            throw new NumberFormatException("значение вне диапазона " + typeName
                    + " [" + min + "; " + max + "]");
        }
        return value;
    }
}
