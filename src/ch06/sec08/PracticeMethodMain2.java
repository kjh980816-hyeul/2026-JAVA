package ch06.sec08;

import java.lang.reflect.Array;
import java.util.Arrays;

public class PracticeMethodMain2 {
    public static void main(String[] args) {
        //PracticeMethod2 객체화
        PracticeMethod2 pm = new PracticeMethod2();

        String randomFileName = pm.getRandomFileName();
        System.out.println("randomFileName: " +randomFileName);

        String originalFileName = "크크크크.dkdk-dkdk.hahahahah.jpeg";
        String ext = pm.getExt(originalFileName);
        System.out.println(ext);

        String rFileName2 = pm.getRandomFileName(originalFileName);
        System.out.println(rFileName2);

        int[] arr = {10,5,8,11};
        int sum = pm.sumArr(arr); // 배열의 모든 값 더한 뒤 리턴
        System.out.println(sum);

        int[] arr2 = pm.deepCopy(arr); // 깊은 복사
        System.out.println(Arrays.toString(arr2));

        int[] arr3 = {-10, -8, -7};
        int max = pm.getMax(arr);
        System.out.println(max);
    }
}
