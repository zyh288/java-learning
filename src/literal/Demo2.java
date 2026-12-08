package literal;

import java.util.Scanner;

public class Demo2 {
    static void main(String[] args) {
        //1.找到Scanner打工人
        Scanner scanner = new Scanner(System.in);

        //2.让Scanner干活
        //接收键盘录入的整数
//        int num = scanner.nextInt();
//        System.out.println("num = " + num);
        //接收键盘录入的小数
        /*double d = scanner.nextDouble();
        System.out.println("d = " + d);*/
        //接收键盘录入的文本
        String str = scanner.next();
        System.out.println("str = " + str);
    }
}
