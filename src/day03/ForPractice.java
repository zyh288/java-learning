package day03;

public class ForPractice {
    static void main(String[] args) {
        //四要素：初始化语句（循环的开始条件）、条件判断语句（循环的结束条件）、条件控制语句（控制变量如何变化）、循环体语句（要重复执行的代码）
        //有一组特殊的数字，从第三项开始，每一项都是前两项的数字和，请问第10项的数字是多少？


        int a = 0 , b = 1;
        //初始条件：a = 0 , b = 1,从第三项开始
        //结束条件：到第10项结束
        //条件控制语句：每次都挪一项
        int c = 0;
        for(int i=3; i<=10; i++){
            c = a + b;
            a = b;
            b = c;
        }
        System.out.println(c);
    }
}
