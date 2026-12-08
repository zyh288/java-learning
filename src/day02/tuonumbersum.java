package day02;

import java.util.Scanner;

public class tuonumbersum {
    static void main(String[] args) {
        Scanner scanner1 = new Scanner(System.in);
        int num1 = scanner1.nextInt();
        Scanner scanner2 = new Scanner(System.in);
        int num2 = scanner2.nextInt();
        int sum = num1 + num2;
        System.out.println("The sum of " + num1 + " and " + num2 + " is " + sum);
    }
}
