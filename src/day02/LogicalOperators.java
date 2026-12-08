package day02;

import java.util.Scanner;

public class LogicalOperators {
    static void main(String[] args) {
        //练习1：键盘录入一个整数，判断这个数字是否在1~10之间
        Scanner scanner1 = new Scanner(System.in);
        int number1 = scanner1.nextInt();
        System.out.println(number1 > 1 & number1 < 10);
        //练习2：键盘录入两个整数，判断这两个数字是否不在1~10之间
        Scanner scanner2 = new Scanner(System.in);
        int number2 = scanner2.nextInt();
        System.out.println(number2 < 1 | number2 > 10);

        //短路逻辑运算符
        //需求1：键盘录入一个四位数，判断这个数字是否为回文数
        Scanner scanner3 = new Scanner(System.in);
        int number3 = scanner3.nextInt();
        int qian = number3 / 1000 % 10;
        int bai = number3 /100 % 10;
        int shi = number3 / 10 % 10;
        int ge = number3 % 10;
        boolean result1 = (qian == ge && bai == shi);
        System.out.println(result1);
        //需求2：寻找7的有缘数，定义一个两位整数，只要该数字包含7或者是7的倍数，就是7的有缘数
        Scanner scanner4 = new Scanner(System.in);
        int number4 = scanner4.nextInt();
        int ge1 = number4 % 10;
        int shi1 = number4 / 10;
        boolean result2 = (ge1 == 7 || shi1 == 7 || number4 % 7 == 0);
        System.out.println(result2);
    }
}
