package ch02.sec01;

public class Mission01 {
    public static void main(String[] args) {
        double d1 = Math.random();
//        System.out.println("d1: " +d1);

        // 5 ~ 17 나오게
        int d2 = (int)(Math.random() * 13.0) + 5;
        System.out.println("d2: " + d2);

    }
}
