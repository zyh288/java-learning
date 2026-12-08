package day02;

import java.util.Scanner;

public class TernaryOperator {
    static void main(String[] args) {
        //格式：关系表达式?表达式1:表达式2；
        //先计算关系表达式的值（true）-> 表达式1；（false）->表达式2
        //利用三元运算符，求两个整数的较大值
        Scanner scanner1 = new Scanner(System.in);
        int a = scanner1.nextInt();
        Scanner scanner2 = new Scanner(System.in);
        int b = scanner2.nextInt();
        int max = a > b ? a : b;
        System.out.println("The maximum value is " + max);

    }
}
