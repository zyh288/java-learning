package day02;

public class TypeConversion {
    static void main(String[] args) {
        //类型不一样不能运算，需要转成同类型的才能运算
        //1.隐式转换（默认）
        /*
        byte -> short -> char -> int -> long -> float -> double
        转换步骤1：如有byte short类型的数据，先提升为int类型
        转换步骤2：把取值范围小的提升为取值范围大的，再进行运算
         */
        //2.强制转换
        /*
        触发时机：强制转换不会自动触发，需要手动书写代码
        书写格式：目标数据类型 变量名 = （目标数据类型）被强转的数据；
         */
        short s1 = 100;
        short s2 = 200;
        //修改方案1
        byte result1 = (byte)(s1 + s2);
        System.out.println(result1);
        //修改方案2
        int result2 = s1 + s2;
        System.out.println(result2);
    }
}
