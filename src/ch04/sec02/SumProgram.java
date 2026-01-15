package ch04.sec02;

/*
숫자를 입력해주세요 (종료 : 0) >> 5
숫자를 입력해주세요 (종료 : 0) >> 10
숫자를 입력해주세요 (종료 : 0) >> 3
숫자를 입력해주세요 (종료 : 0) >> 0

합계: 18
 */

import java.util.Scanner;

public class SumProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int result = 0;
        while(true) {
            System.out.println("숫자를 입력해주세요 (종료: 0)");
            String choice = scanner.nextLine();
            if (choice.equals("0")) {
                break;
            } else {
                result += Integer.parseInt(choice); }
            System.out.printf("현재까지의 합 :  %,d\n" , result);
        }
        System.out.printf("합계 : %,d\n " , result);
        System.out.println("----End----");
    }
}
