package ch04.sec02;

public class IfElseIfElseExample2 {
    public static void main(String[] args) {
        int score = (int)(Math.random() * 81.0) + 20; // 20~100사이 랜덤값
        System.out.printf("score: %d\n",score);
        /*
        90점 이상 "A" 출력
        80~89 "B" 출력
        70~79 "C" 출력
        나머지 "D" 출력
         */
        String result = "A";
        if (score <70) {
            result = "D";
        } else if (score <80) {
            result = "C";
        } else if (score < 90) {
            result = "B";
        }
        System.out.println("등급은: " + result);
    }
}
