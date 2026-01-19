package ch06.sec08;

import java.util.UUID;

public class PracticeMethod2 {

    public String getRandomFileName() {
        return UUID.randomUUID().toString();
    }

    public String getExt(String filename) {
        int num = filename.lastIndexOf(".");
        String val1 = filename.substring(num);
        return val1;
    }
    public String getRandomFileName(String filename) {
        return getRandomFileName() + getExt(filename);
    }

    public int sumArr(int[] arr) {
        int s = arr[0];
        for(int i = 1 ; i<arr.length ; i++) {
            s += arr[i];
        }
        return s;
    }

    public int[] deepCopy(int[] arr) {
        int[] arr2 = new int[arr.length];
        for(int i = 0 ; i <arr.length ; i++) {
            arr2[i] = arr[i];
        }
        return arr2;
    }

    public int getMax(int[] arr) {
        int max = arr[0];
        for(int i = 1 ; i < arr.length ; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
