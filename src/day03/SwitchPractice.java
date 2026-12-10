package day03;

import java.util.Scanner;

public class SwitchPractice {
    static void main(String[] args) {
        //1.表达式：结果（字符/整数byte short int/枚举/字符串）（不能是long 不能是小数）--->跳转表，索引不支持小数，也不支持大的整数long
        //2.case:被匹配的值，只能是真实的数据，不能是变量
        //3.case:值不允许重复
        //4.break:表示中断，结束的意思，结束switch语句
        //5.default:所有情况都不匹配，执行该处的内容

        /*
        * 1.default的位置与省略：
        *     位置：case和default是没有标准的上下之分，位置可以任意书写
        *           为了观看比较方便，提高代码的阅读性
        *           一般来讲，case从小到大依次书写的，defalut是写在最下面的
        *     省略：default可以省略，在此时如果所有的case都不匹配，则没有任何的输出结果
        * 2.case穿透：
        *       在我们写代码的时候，如果break没有写，此时就会触发case穿透现象
        *   执行流程：
        *       1.拿着小括号中表达式的值跟下面的case进行匹配
        *       2.如果匹配上了，就会执行case里面的语句体，遇到break结束整个switch（正常情况）
        *       3.如果在执行语句体的时候没有看到break,那么程序会继续执行下一个case的语句体，直到遇到break或者switch结束
        *   应用场景：
        *       当多个case的语句体重复的时候，利用case穿透节省代码
        * 3.switch新特性：JDK12预览版   JDK14正式版
        *        一、箭头标签    case 1 -> {System.out.println("冬季")};  这种写法不会有case穿透
        *        二、case后面可以跟多个值    case 1,2,3 -> {System.out.println("冬季")};  这种写法可以省略break，也可以避免重复
        *        三、switch可以有运行结果
        *        四、yield关键字：给switch语句返回一个值，并结束switch语句
        * */

        //定义用户输入的月份变量
        System.out.println("请输入月份：");
        Scanner scanner = new Scanner(System.in);
        int month = scanner.nextInt();
        switch (month){
            case 1:
            case 2:
            case 12:
                System.out.println("冬季");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("春季");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("夏季");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("秋季");
                break;
            default:
                System.out.println("输入的月份有误");
                break;
        }

    }
}
