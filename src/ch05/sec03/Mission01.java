package ch05.sec03;

public class Mission01 {
    public static void main(String[] args) {
        String fileNm = "abc12-jjk-bbb.kkk.jpeg";

        //유연하게 코드 짜야 한다.
        //확장자명 알고싶어.
        int rel = fileNm.lastIndexOf(".");
        String val1 = fileNm.substring(rel+1);
        System.out.println((val1));
    }
}
