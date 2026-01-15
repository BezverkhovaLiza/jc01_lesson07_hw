package edu.jc1.less07.start;

public class Task01 {
    public static void main(String[] args) {
        int[] ar1 = {1, -8, 4, -5, 6};
        int[] ar2 = new int[ar1.length];

        int n = 4;

        for(int i = 0; i < ar1.length; i++){
            if(i + n == ar1.length){
                ar2[0] = ar1[i];
            }
            else{
                continue;
            }
        }

        for(int i = 1; i < ar1.length; i++){
            if(i - n >= 0) {
                ar2[i] = ar1[i - n];
            }
            else{
                ar2[i] = ar1[ar1.length - Math.abs(i-n)];
            }
        }

        for(int i = 0; i < ar2.length; i++){
            System.out.print(ar2[i] + " ");
        }
    }
}
