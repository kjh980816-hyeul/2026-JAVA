package ch03.se01;

public class InfinityAndNaNCheckExample {
    public static void main(String[] args) {
        int x = 5;
        int y = 0;
        double y2 = 0;

        // System.out.println(x / y); // runtime 에러 발생
        // System.out.println(x / y2); // Infinity
        // System.out.println(x % y); // 에러 발생
       //  System.out.println(x % y2); // NaN
        double result = x / y2;
        // double result = x % y2;
        if(Double.isInfinite(result)) {
            System.out.println("연산불가");
        } else if(Double.isNaN(result)){
            System.out.println("연산불가");
        } else {
            System.out.println("result: " + result);
        }
    }
}
