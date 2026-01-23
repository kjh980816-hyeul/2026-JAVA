package ch04.sec03;

public class SwitchExample {
    public static void main(String[] args) {
        int num = (int)(Math.random()*6.0)+1;
        System.out.println(num);
        switch (num) {
            case 1:
            case 3:
            case 5:
                System.out.println("홀수입니다.");
                break;
            default:
                System.out.println("짝수입니다.");
                break;
        }
    }
}
