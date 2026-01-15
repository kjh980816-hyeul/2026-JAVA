package ch05.sec03;

public class CharAtExample {
    public static void main(String[] args) {
        String ssn = "950624-1230123";
        int len = ssn.length(); // 배열은 속성(ssn.length), String은 메소드(ssn.length())

        char gender = ssn.charAt(7);

        if (gender == '1' || gender == '3') {
            System.out.println("성별은 남자입니다.");
        } else if (gender == '2' || gender == '4') {
            System.out.println("성별은 여자입니다.");
        } else {
            System.out.println("한국인이 아닙니다.");
        }

//        switch(gender) {
//            case '2': case'4':
//                System.out.println("여자");
//                break;
//            case '1': case '3':
//                System.out.println("남자");
//            default:
//                System.out.println("다시 확인해주세요");
//        }

    }
}
