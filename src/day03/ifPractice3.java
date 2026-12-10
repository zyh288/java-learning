package day03;

import java.util.Scanner;

public class ifPractice3 {
    static void main(String[] args) {
//        //卡拉兹函数定义如下：
//        //给定正整数n，当n为奇数时，执行n=3n+1；当n为偶数时，执行n=n/2。
//
//        //1.定义一个正整数变量
//        Scanner scanner = new Scanner(System.in);
//        int n = scanner.nextInt();
//        //2.判断n是否为奇数或偶数，并执行相应的操作
//        if(n%2==0){
//            n = n/2;
//        }else {
//            n = 3*n+1;
//        }
//        System.out.println(n);

        /*
        * 如果一个整数是偶数且大于50，我们称其为牛妹数。给定一个整数n，判断是否为牛妹数
        * 输入：一个整数n，满足1<=n<=100
        * 输出：是牛妹数(输出yes)或不是牛妹数(输出no)
        * */
        Scanner scanner1 = new Scanner(System.in);
        int n = scanner1.nextInt();
        if(n%2==0 && n>50){
            System.out.println("yes");
        }else {
            System.out.println("no");
        }
    }
}
