package ch16.sec04;

public class LambdaExample {
    public static void main(String[] args) {
        //Person 객체화
        Person p = new Person();
        p.action((double x, double y) -> x+y, 10.0, 12.2);

    }
}
