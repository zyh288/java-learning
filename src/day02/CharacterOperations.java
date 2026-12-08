package day02;

public class CharacterOperations {
    static void main(String[] args) {
        //实现字母的大小写转换，将大写字母转化为小写字母

       //1.定义变量记录大写字母
        char uppercase = 'A';
        //2.定义变量记录小写字母
        char lowercase = (char)(uppercase + 32);
        //3.输出结果
        System.out.println(lowercase);

    }
}
