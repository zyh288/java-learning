package day02;

import java.util.Scanner;

public class Splitnumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int firstDigit = number % 10;
        int secondDigit = (number / 10) % 10;
        int thirdDigit = number / 100;
        System.out.println("个位是 " + firstDigit);
        System.out.println("十位是 " + secondDigit);
        System.out.println("百位是 " + thirdDigit);
        scanner.close();
    }
}
