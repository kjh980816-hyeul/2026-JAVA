package ch04.sec02;

public class PrintStarRectangle {
    public static void main(String[] args) {
        int star = (int)(Math.random() * 4.0) +3;

        // star 값에 따라서 사각형이 만들어지게 만들어라

        System.out.println(star);
        for(int x = 0 ; x < star ; x++) {
            for (int i = 0; i < star; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
