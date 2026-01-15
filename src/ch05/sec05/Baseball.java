package ch05.sec05;

import java.util.Arrays;
import java.util.Scanner;

public class Baseball {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int[] arr = new int[3];

        for(int i = 0 ; i< arr.length; i++) { // 값 대입 담당
            arr[i] = (int)(Math.random() * 9.0) + 1;
            for(int k = 0; k<i; k++) { // 중복 체크 담당
                if(arr[k] == arr[i]) {
                    i--;
                    break;
                }
            }
        }
        int Str = 0;
        int Ball = 0;
        while (true) {
            System.out.println("숫자 세가지를 입력하시오");
            String Base = scanner.nextLine();
            char Base1 = Base.charAt(0);
            char Base2 = Base.charAt(1);
            char Base3 = Base.charAt(2);
            String newArr = Arrays.toString(arr);
            System.out.println(Arrays.toString(arr));
            if (Base.equals(newArr)) {
                System.out.println("정답입니다!");
                break;
            }
            for( int i = 0 ; i <= arr.length ; i++) {
                if (Base1 == arr[0]) {
                    Str += 1;
                } else if (Base1 == arr[i]) {
                    Ball += 1;
                }
            }
            for( int i = 0 ; i <= arr.length ; i++) {
                if (Base2 == arr[0]) {
                    Str += 1;
                } else if (Base2 == arr[i]) {
                    Ball += 1;
                }
            }
            for( int i = 0 ; i <= arr.length ; i++) {
                if (Base3 == arr[0]) {
                    Str += 1;
                } else if (Base3 == arr[i]) {
                    Ball += 1;
                }
            }
            System.out.printf("%d스트라이크 %d볼 입니다.", Str, Ball);
        }
    }
}
