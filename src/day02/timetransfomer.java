package day02;

import java.util.Scanner;

public class timetransfomer {
    static void main(String[] args) {
      /* //1.
        Scanner scanner = new Scanner(System.in);
        int time = scanner.nextInt();
        int hour = time/(60*60);
        int minute = (time-(hour*60*60))/60;
        int second = time - (hour*60*60) - (minute*60);
        System.out.println(hour + ":" + minute + ":" + second);
        scanner.close();*/
        //2.
        Scanner scanner = new Scanner(System.in);
        int time = scanner.nextInt();
        int hour = time/(60*60);
        int minute = time % (60*60) / 60;
        int second = time % (60*60) % 60;
    }
}
