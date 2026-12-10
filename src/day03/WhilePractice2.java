package day03;

public class WhilePractice2 {
    static void main(String[] args) {
        /*
        * 需求：世界最高山峰珠穆朗玛峰高度是：8848.86米=8848860毫米，
        *       假如我有一张足够大的纸，它的厚度是0.1毫米。
        *       请问，该纸张折叠多少次，可以折成珠穆朗玛峰的高度？
        * */
        //使用while循环
        //定义变量纸张的厚度
        double thickness = 0.1;
        //定义折叠的次数
        int times = 0;
        while (thickness < 8848860) {
            thickness *= 2;
            times++;
        }
        System.out.println("该纸张折叠" + times + "次，可以折成珠穆朗玛峰的高度");
    }
}
