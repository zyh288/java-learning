package day03;

public class ContinuePractice {
    static void main(String[] args) {
        //continue:不能单独书写，只能写在循环中，结束本次循环，继续下次循环
        for (int i = 0; i < 10; i++) {
            if(i==3) continue;
            System.out.println("i = " + i);
        }
    }
}
