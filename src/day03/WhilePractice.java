package day03;

public class WhilePractice {
    static void main(String[] args) {
        /*for和while的区别：
              for循环中：知道循环次数或者循环的范围
              while循环中：不知道循环的次数和范围，只知道循环的结束条件
         */
        //假设你在银行投资了100000元，银行给出的复利是1.7%，问多少年后能实现本金翻倍？

        //使用while循环实现
        double principal = 100000;
        double interestRate = 0.017;
        double target = principal * 2;
        int years = 0;
        while (principal < target) {
            principal = principal + principal * interestRate;
            years++;
        }
        System.out.println("需要" + years + "年后能实现本金翻倍");
    }
}
