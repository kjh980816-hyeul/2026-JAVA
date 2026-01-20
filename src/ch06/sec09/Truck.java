package ch06.sec09;

public class Truck {
    /* static은 객체생성과는 무관하다. 공간이 무조건 하나이다.
    static을 사용할 때는 클래스명. 으로 사용한다.
    객체생성을 하지 않아도 이미 공간 할당이 된다.
     */
    static String company;
    String model;

    void introduce() {
        System.out.printf("company: %s, model: %s\n"
                            , Truck.company, model);

        run();
    }



    static void run() {
        //static이 안붙은 속성이나 메소드를 사용하려면 객체화 해야됨
        Truck t = new Truck();
        t.model = "15톤";
        System.out.printf("%s 회사의 %s 모델의 차량이 달린다.\n", company, t.model);
    }
}
