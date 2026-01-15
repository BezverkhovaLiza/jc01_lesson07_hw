package edu.jc1.less07.start;

public class Task04 {
    public static void main(String[] args) {
        int[] ar = new int[5];

        ar[0] = 1; ar[1] = -8; ar[2] = 8; ar[3] = -5; ar[4] = 6;

        int max1 = ar[0];
        int max2 = 0;
        for(int i = 0; i < ar.length; i++){
            if(ar[i] > max1){
                max1 = ar[i];
            }
        }

        for(int i = 0; i < ar.length; i++){
            if(ar[i] == max1){
                continue;
            }
            else{
                if(ar[i] > max2){
                    max2 = ar[i];
                }
            }
        }

        System.out.println("Второе по величине число: " + max2);
    }
}
