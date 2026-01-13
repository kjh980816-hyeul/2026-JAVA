package ch02.sec01;

public class VariableExchangeExample {
    public static void main (String[] args) {
        int x = 3;
        int y = 5;
        // ----- [start] 대신, 3, 5 리터럴 사용 금지!!

        int i = x;
        x = y;
        y= i;

        // ----- [end]


        System.out.println("x:" + x + ",y:" + y);
        System.out.printf("x:%d, y:%d\n", x, y);
        // d: 정수 / f: 실수 / s: 문자열 / b: boolean / 타입 잘 맞춰야됨

    }
}
