package ch02.sec01;

public class UsingPrintf {
    public static void main(String[] args) {
        String name = "홍길동";
        int age = 22;
        double height = 176.5;
        char bloodType = 'A';
        boolean isMan = true;

        System.out.println(name + "의 나이는 " + age + "세이며, 키는 " + height + "cm이고 혈액형은 " + bloodType + "형이고 " +
                "성별은 남자인가? " + isMan);
        System.out.printf("%s의 나이는 %d세이며, 키는 %.1fcm이며 혈액형은 %c형이고 성별은 남자인가? %b\n",
                name, age, height, bloodType, isMan);
        System.out.printf("가격: %d\n", 1_000_000); //실행결과는 1000000과 똑같지만 보기 편하다
        System.out.printf("가격: %,d\n", 1000000);

        String result = String.format("(2)가격: %d\n", 1000000); // "(2)가격 1,000,000"
        System.out.println(result);

        int mon = 5;
        int day = 9;

        // 월, 일을 합쳐서 항상 4자리로 만들고 싶을 때, 00-00, 월도 2자리, 일도 2자리
        System.out.printf("%02d-%02d\n", mon, day);
        System.out.printf("%2d-%2d", mon, day); // 두자리를 차지했지만 0은 따로 들어가진 않음
    }
}
