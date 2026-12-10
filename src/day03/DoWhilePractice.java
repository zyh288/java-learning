package day03;

public class DoWhilePractice {
    static void main(String[] args) {
        /*
        *  特点：先执行后判断，循环体至少执行一次
        * for,while的特点：先判断后执行
        * */
        int i = 0;
        do {
            System.out.println("i = " + i);
            i++;
        } while (i < 5);
    }
}
