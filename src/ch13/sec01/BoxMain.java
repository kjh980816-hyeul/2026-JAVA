package ch13.sec01;

public class BoxMain {
    public static void main(String[] args) {
        Box<Integer> boxInt = new Box<>(); // 객체화가 될 때 타입이 결정!
        boxInt.setContent(10);
        int r1 = boxInt.getContent();

        Box<String> boxString = new Box<>();
        boxString.setContent("하하");
        String r2 = boxString.getContent();
    }
}
