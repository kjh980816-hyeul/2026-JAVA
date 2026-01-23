package ch04.sec03;

public class SwitchExpressionExample2 {
    public static void main(String[] args) {
        String grade = "GOLD"; // VIP, GOLD, NORMAL
        /*
        VIP는 가격에 10% 할인 가격
        GOLD는 가격에 5% 할인 가격
        NORMAL은 할인 없는 가격
         */
        int price = 10_000; // 제품 가격

        int buyPrice = switch (grade) {
            case "VIP" -> {
                double a = price*0.1;
                yield (int)a;
            }
            case "GOLD" -> {
                double a = price*0.05;
                yield (int)a;
            }
            default -> 0;
        };
        System.out.println(buyPrice);
    }
}
