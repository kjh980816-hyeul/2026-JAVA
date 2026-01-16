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

}
