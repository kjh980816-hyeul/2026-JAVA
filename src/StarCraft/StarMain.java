package StarCraft;

public class StarMain {
    public static void main(String[] args) {
        Tank t1 = new Tank();
        Tank t2 = new Tank();
        Tank t3 = new Tank();
        Tank t4 = new Tank();
        t1.changeMode(); // 시즈모드 ON

        t1.changeMode(); // 시즈모드 OFF

        t1.changeMode(); // 시즈모드 ON
    }
}
