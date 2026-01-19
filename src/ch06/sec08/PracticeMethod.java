package ch06.sec08;

public class PracticeMethod {
    public void abs(int n1) {
        int result = 0;
        if(n1 > 0) {
            result = n1;
        } else {
            result = -n1;
        }
        System.out.println(result);
    }

    public int random(int num) {
        return (int)(Math.random()*num);
    }

    public int random(int n1, int n2) {
        return (int)(Math.random()*(n2+n1)+n1);
    }

    public String getGrade(int grade) {
        String g = "C";
        if(grade > 90) {
            g = "A";
        } else if(grade > 80) {
            g = "B";
        }
        return g;
    }

    public void printStar(int num) {
        for(int i = 0 ; i < num ; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    public void printStarTriangle(int star) {
        for(int i = 0; i <star ; i++) {
            for(int k = 0 ; k <= i ; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
//        for(int k = 1; k<=star; k++) {
//            printStar(k);
//        } 이게 개발자다;;
    }

    public void printStarRectangle(int x) {
        for(int k = 1 ; k <= x ; k++) {
            printStar(x);
        }
    }

    public void gugudan(int num) {
        for(int i = 1 ; i < 10 ; i ++) {
            System.out.printf("%d X %d = %d\n", num , i, num*i);
        }
    }

    public void gugudan(int n1, int n2) {
        for(int i = n1 ; i <= n2 ; i++) {
            gugudan(i);
        }
    }
    public int sum(int n1, int n2) {
        int sum = 0;
        for(int i = n1 ; i<=n2 ; i++) {
            sum += i;
        }
        return sum;
    }
}
