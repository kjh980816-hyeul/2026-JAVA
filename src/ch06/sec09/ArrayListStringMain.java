package ch06.sec09;

import java.util.Arrays;

public class ArrayListStringMain {
    public static void main(String[] args) {
        ArrayListString List = new ArrayListString();

        System.out.println(Arrays.toString(List.arr));
        List.add("하하");
        System.out.println(Arrays.toString(List.arr));
        List.add("후후");
        System.out.println(Arrays.toString(List.arr));
        List.add("크크");
        System.out.println(Arrays.toString(List.arr));
        List.add("와우");
        System.out.println(Arrays.toString(List.arr));
        List.add("대단해");
        System.out.println(Arrays.toString(List.arr));

        String val = List.get(1);
        System.out.println(val);

        // 가장 마지막방에 있는 값 삭제, 삭제 한 값 리턴
        String removeVal = List.remove();
        System.out.println(removeVal);
        System.out.println(Arrays.toString(List.arr));

        List.add(1,"나야");
        System.out.println(Arrays.toString(List.arr));

        String removeVal2 = List.remove(2);
        System.out.println(removeVal2);
        System.out.println(Arrays.toString(List.arr));

        String removeVal3 = List.get(1); // 주소값으로 해야함.
        System.out.println(removeVal3);
        List.remove(removeVal3);
        System.out.println(Arrays.toString(List.arr));


    }
}
