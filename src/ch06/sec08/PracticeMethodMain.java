package ch06.sec08;

public class PracticeMethodMain {
    //PracticeMethod 객체화 해주세요
    public static void main(String[] args) {
        PracticeMethod pm = new PracticeMethod();
        pm.abs(10); // 10
        pm.abs(-10); // -10
        pm.abs(-8); // 8

        int r1 = pm.random(10); // 0~9 랜덤값
        int r2 = pm.random(20); // 0~19 랜덤값

        System.out.println(r1);
        System.out.println(r2);

        int r3 = pm.random(2,10); // 2~9 랜덤값
        int r4 = pm.random(10,15); // 10~14 랜덤값

        System.out.println(r3);
        System.out.println(r4);
    }

}
