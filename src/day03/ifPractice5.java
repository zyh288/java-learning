package day03;

public class ifPractice5 {
    static void main(String[] args) {
        //直角坐标系位置判断
        //输入变量x,y,判断其位置

        //1.定义变量x,y
        int x = 10;
        int y = 10;
        //2.判断x,y的位置
        if(x>0 && y>0){
            System.out.println("第一象限");
        }else if(x<0 && y>0){
            System.out.println("第二象限");
        }else if(x<0 && y<0){
            System.out.println("第三象限");
        }else if(x>0 && y<0){
            System.out.println("第四象限");
        }else if(x==0 && y!=0){
            System.out.println("y轴");
        }else if(x!=0 && y==0){
            System.out.println("x轴");
        }else{
            System.out.println("原点");
        }

    }
}
