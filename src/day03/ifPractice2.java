package day03;

import java.util.Scanner;

public class ifPractice2 {
    static void main(String[] args) {
      /*  //需求：定义一个小数表示考试成绩
        //判断学生的考试成绩，如果大于等于60分输出通过，否则不通过

        //1.定义一个小数表示考试成绩
        double score = 200;
        //2.判断学生的考试成绩，如果大于等于60分输出通过，否则不通过

        //先对成绩是否合理进行判断
        if(score>=0 && score<=100){
            if(score>=60){
                System.out.println("通过");
            }else{
                System.out.println("不通过");
            }
        }else{
            System.out.println("成绩不合理");
        }

        */

        /*需求：小明在每次订外卖都会在多家平台对比，看谁的优惠力度更大
        *   已知：
        *        饿了么App：全场9折优惠
        *       美团App：满100减10优惠
        *   请问1：小明买了一吨烧烤50元，在哪家下单更划算
        *   请问2：如果价格不确定，数据由键盘录入而来呢？
        * */

//        //1.定义一个价格变量
//        double price = 50;
//        //2.判断在饿了么App和美团App下单的优惠价格
//        double priceelm = price * 0.9;
//        double pricemeituan = price;
//        if(price>=100){
//           pricemeituan = price - 10;
//        }
//        if(priceelm<pricemeituan){
//            System.out.println("在饿了么App下单更划算");
//        }else{
//            System.out.println("在美团App下单更划算");
//        }

        //1.定义一个价格变量
        //变量只在所属的大括号中有效！！！！！！！！
        System.out.println("请输入价格：");
        Scanner scanner = new Scanner(System.in);
        double price = scanner.nextDouble();
        //2.判断在饿了么App和美团App下单的优惠价格
        double priceelm = price * 0.9;
        double pricemeituan = price;
        if(price>=100){
           pricemeituan = price - 10;
        }
        if(priceelm<pricemeituan){
            System.out.println("在饿了么App下单更划算");
        }else{
            System.out.println("在美团App下单更划算");
        }
    }
}
