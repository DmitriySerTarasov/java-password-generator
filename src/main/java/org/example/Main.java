package org.example;


import java.util.Arrays;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int length = 0;

        while (true) {

            System.out.println("Выберите длину пароля: ");
            length = scanner.nextInt();
            scanner.nextLine();
            if (length > 0) {
                break;

            }
            System.out.println("длина должна быть положительной и больше 0");
        }

        String complexity = "";

        while (true) {

            System.out.println("Выбирите сложность пароля (easy, medium, hard) : ");
            complexity = scanner.nextLine();
            if (complexity.equals("easy") || complexity.equals("medium") || complexity.equals("hard")) {
                break;
            }
            System.out.println("выбери один из предложенных вариантов");
        }


        String password = generatePassword(length, complexity);

        System.out.println("Ваш пароль " + password);

        while (true) {
            System.out.println("Хотите продолжить генерацию паролей (да/нет)?");
            String answer = scanner.nextLine();

            if (answer.equals("нет")) {
                scanner.close();
                return;
            } else if (answer.equals("да")) {
                break;
            }
            System.out.println("нужно ввести 'да' или 'нет'.");


        }


    }

    public static String easyPassword() {
        String letters = "abcdefghijklmnopqrstuvwxyz";
        String result = "";

        for (int i = 0; i < 8; i++) {
            int index = (int) (Math.random() * letters.length());
            result += letters.charAt(index);
        }
        return result;


    }

    public static String generatePassword(int length, String complexity) {

        String symbol = "";

        String easy = "abcdefghijklmnopqrstuvwxyz";
        String medium = "abcdefghijklmnopqrstuvwxyz0123456789";
        String hard = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*()";

        if (complexity.equals("easy")) {
            symbol = "abcdefghijklmnopqrstuvwxyz";
        } else if (complexity.equals("medium")) {
            symbol = "abcdefghijklmnopqrstuvwxyz0123456789";
        } else if (complexity.equals("hard")) {
            symbol = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*()";
        } else {
            System.out.println("Нужно выбрать что-то из предложенного списка.");
        }

        String result = "";
        for (int i = 0; i < length; i++) {
            int index = (int) (Math.random() * symbol.length());
            result += symbol.charAt(index);
        }


        return result;

    }


}









