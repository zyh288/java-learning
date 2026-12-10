package day03;

import java.util.Scanner;

public class ifPractice {
    static void main(String[] args) {
        /*
          if的细节：
              1.if语句大括号的位置
                      左括号写在上一行的末尾，不要单独写一行
              2.if语句大括号的省略
                      如果if语句大括号后面只有一条语句，可以省略大括号，但是不推荐
              3.小括号后面不能有分号
                      小括号后面不能有分号，这样会拆开if的语句结构
              4.判断布尔类型的变量
                       判断布尔类型的变量，直接把变量写在小括号中即可

         */

        //需求：初始最大生命值200，受到X点伤害，技能恢复Y点血，X和Y由键盘录入而来
        //假设，游戏人物不会死亡，最少1点血
        //问：最终游戏人物血量是多少？

        int maxLife = 200;
        Scanner scanner1 = new Scanner(System.in);
        int X = scanner1.nextInt();
        Scanner scanner2 = new Scanner(System.in);
        int Y = scanner2.nextInt();
        int finalLife = maxLife - X + Y;
        if(finalLife >= 1 && finalLife <= maxLife){
            System.out.println("最终游戏人物血量是：" + finalLife);
        }else {
            if(finalLife < 1) System.out.println("最终游戏人物血量是：1");
            if(finalLife > maxLife) System.out.println("最终游戏人物血量是：" + maxLife);
        }
    }
}
