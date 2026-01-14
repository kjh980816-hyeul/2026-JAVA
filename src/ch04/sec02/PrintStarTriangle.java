package ch04.sec02;

public class PrintStarTriangle {
    public static void main(String[] args) {
        int star = (int)(Math.random() * 4.0) +3;

        // if star = 3
        // *
        // **
        // ***

        System.out.println("star: " + star);
        for (int i = 0 ; i < star ; i++) {
            for (int x = 0 ; x <= i ; x ++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
