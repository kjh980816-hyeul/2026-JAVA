package ch05.sec06;
import java.util.Arrays;
import java.util.Scanner;

public class NumberBaseballGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int COUNT = 4;


        int[] arr = new int[COUNT];

        for(int i = 0 ; i< arr.length; i++) { // 값 대입 담당
            arr[i] = (int)(Math.random() * 9.0) + 1;
            for(int k = 0; k<i; k++) { // 중복 체크 담당
                if(arr[k] == arr[i]) {
                    i--;
                    break;
                }
            }
        }
        System.out.println("신나는 숫자야구~");
//        System.out.println(Arrays.toString(arr));
        int Str = 0;
        int Ball = 0;
        while (Str != COUNT) {
            Str = 0;
            Ball = 0;
            System.out.printf("숫자 %d자리를 입력하시오\n", COUNT);
            String Base = scanner.nextLine();
            int[] UserNum = new int[COUNT];
            for (int i = 0 ; i < UserNum.length ; i++) {
                UserNum[i] = Base.charAt(i) - '0';
            }
            for( int i = 0 ; i < arr.length ; i++) {
                if (UserNum[i] == arr[i]) {
                    Str += 1;
                }
                for(int k = 0 ; k<arr.length ; k++) {
                     if ( i != k) {
                        if(UserNum[i] == arr[k]) {
                            Ball += 1;
                        }
                    }
                }
            }
            System.out.printf("%d스트라이크 %d볼 입니다.\n", Str, Ball);
        }
        System.out.println("축하합니다. 정답입니다.");
    }
}
