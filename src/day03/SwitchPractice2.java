package day03;

public class SwitchPractice2 {
    static void main(String[] args) {
        //利用switch模拟计算器 + - * /
        int a = 10;
        int b = 20;
        String operator = "+";
        int result = switch (operator){
            case "+" ->{
                int sum= a + b;
                yield sum;
            }
            case "-" ->{
                int difference = a - b;
                yield difference;
            }
            case "*" ->  a * b;
            case "/" ->{
                int quotient = a / b;
                yield quotient;
            }
            default -> 0;
        };
    }
}
