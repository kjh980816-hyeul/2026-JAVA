package ch02.sec01;
// p.64
public class OperationPromotionExample {
    public static void main(String[] args) {
        int n1 = 10;
        int n2 = 3;
        int result = n1 / n2;
        System.out.println("result: " + result);

        float result1 = (float)n1/n2;
        // n1이 float로 형변환이 되면서 n2는 promotion(자동형변환)이 되어 식이 진행된다.
        System.out.println("result1: " + result1);
        System.out.printf("답은? %.1f\n" , result1);

        char c1 = 'A';
        System.out.printf("%c - %d\n", c1, (int)c1);

        int i1 = c1 + 2;
        System.out.printf("%c - %d\n", (char)i1, i1);

        String str = "AC"; // 0: 65, 1:67
        System.out.println("str: " + str);
    }
}
