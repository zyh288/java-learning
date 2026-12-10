package day03;

import java.util.Scanner;

public class ForPractice2 {
    static void main(String[] args) {
        //计算以下数列前n项的和：
        //S(n) = 1 - 2 + 3 - 4 + ... + n

        //定义变量：和
        int sum = 0;
        //输入n的值
        System.out.println("请输入n的值：");
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        //循环：从1到n
        //开始条件：i = 1
        //结束条件：i = n;
        //判断控制语句：i++;
        for(int i = 1; i <= n; i++){
            if(i%2==0) sum-=i;
            else sum+=i;
        }
        System.out.println(sum);
    }
}
