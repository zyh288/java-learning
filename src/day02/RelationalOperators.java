package day02;

import java.util.Scanner;

public class RelationalOperators {
    static void main(String[] args) {
        //键盘录入一个3位数，判断是否能被3整除
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        System.out.println(number % 3 == 0);
    }
}
