package literal;

public class LiteralDemo1 {
   public static void main(String[] args) {
       //BMI = 体重 / 身高的平方

       //1.定义变量记录我的体重
       double weight = 46.3;
       //2.定义变量记录我的身高
       double height = 1.65;
       //3.计算BMI
       double bmi = weight / (height * height);
       //4.输出结果
       System.out.println("我的BMI是:" + bmi);

       //标准BMI范围是18.5到24.9
       //计算出你当前的身高，在标准BMI下，最多是多少千克？
       //1.定义身高
       height = 1.65;
       //2.定义最多千克
       double maxWeight;
       maxWeight = 24.9 * (height * height);
       System.out.println("在标准BMI下，最多是多少千克？" + maxWeight);
    }
}
