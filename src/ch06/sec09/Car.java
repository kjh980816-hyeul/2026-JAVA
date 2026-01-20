package ch06.sec09;

public class Car {
    String model;
    int speed;

    // 생성자는 함수와 다르게 객체를 생성할 때만 생성할 수 있다.
    public Car() {
        this("소나타"); // this()는 생성자에서 다른 생성자를 호출할 때 쓴다
    }

    public Car(String model) {
        this.model = model; // 이름이 다르다면 생략 가능함
        this.introduce(); // this.은 생략 가능하다
    }

    public void introduce() {
        System.out.printf("모델명: %s\n", this.model);
    }
}
