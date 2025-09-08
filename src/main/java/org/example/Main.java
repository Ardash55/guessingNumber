package org.example;
import java.util.Scanner;
import java.util.Random;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Введите минимальное возможное значение");
        int minNum = sc.nextInt();
        System.out.println("Введите максимальное значение");
        int maxNum = sc.nextInt();
        int randomNumber = random.nextInt(maxNum - minNum + 1) + minNum;
        System.out.println("Готово. Введите свое число");
        int userNumber = sc.nextInt();
        if ((userNumber != randomNumber)) {
            while (userNumber != randomNumber) {
                if (userNumber > randomNumber) {
                    System.out.println("Неверно. Ваше число больше загаданного");
                    System.out.println("Введите новое число");
                    userNumber = sc.nextInt();
                } else if (userNumber < randomNumber) {
                    System.out.println("Неверно. Ваше число меньше загаданного");
                    System.out.println("Введите новое число");
                    userNumber = sc.nextInt();
                } else if(userNumber == randomNumber) {
                    System.out.println("Верно! Загаданное число - " + randomNumber);
                }
            }
            System.out.println("Верно! Загаданное число - " + randomNumber);
        }  else if (userNumber == randomNumber) {
            System.out.println("Верно! Загаданное число - " + randomNumber);
        }
    }
}