package day03;

public class ifPractice4 {
    static void main(String[] args) {
        //If的三种格式下，存在多个判断的范围如果有重叠。A范围<B范围。
        //记得：小范围写在上面，大范围写在下面。


        //1.定义变量记录商品的价格
        double price = 1000;
        //2.定义变量记录使用优惠券之后，可以少付的钱
        double discountPrice = 0;
        //3.计算使用优惠券之后，可以少付的钱
        if(price>0){
            if(price<10) discountPrice = 0;
            else if(price < 50) discountPrice = 8;
            else if(price < 100) discountPrice = 30;
            else if(price < 200) discountPrice = 50;
            else discountPrice = 90;
        }else{
            System.out.println("商品价格有误");
        }
        //4.定义变量记录使用会员卡之后，可以少付的钱
        double memberDiscount = price * 0.2;
        //5.判断
        if(discountPrice > memberDiscount){
            System.out.println("使用优惠券更划算");
        }else if(memberDiscount > discountPrice){
            System.out.println("使用会员卡更划算");
        }else{
            System.out.println("优惠券和会员卡一样划算");
        }
    }
}
