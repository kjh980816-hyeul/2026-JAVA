package ch05.sec05;

import java.util.Arrays;

public class ArrayValueAdd2 {
    public static void main(String[] args) {
        int[] arr = {2,4,8,10,11};

        int value = 22;
        int idx = 2;
        // [2, 4, 22, 8, 10, 11]
        int[] arr2 = new int[arr.length+1];
//        for (int i = 0 ; i<arr.length ; i++) {
//            if(idx == i) {
//                arr2[i] = value;
//            } else if (i < idx) {
//                    arr2[i] = arr[i];
//            } else if (i > idx) {
//                arr2[idx+1] = arr[idx];
//                arr2[i+1] = arr[i];
//            }
//        }
//        System.out.println(Arrays.toString(arr2));


        arr2[idx] = value;

        for(int i = 0; i<idx; i++) {
            arr2[i] = arr[i];
        }
        for(int i =idx ; i<arr.length;i++) {
            arr2[i+1] = arr[i];
        }

        System.out.println(Arrays.toString(arr2));
    }
}
