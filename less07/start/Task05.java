package edu.jc1.less07.start;

import java.util.Arrays;
import java.util.Random;

public class Task05 {
    public static void main(String[] args){
        int[] ar = new int[10];
        int n = 3;
        Random rand = new Random();

        for(int i = 0; i < ar.length; i++){
            ar[i] = rand.nextInt(1, n + 1);
            System.out.print(ar[i] + " ");
        }

        System.out.println("");

        int[] arN = new int[n];

        for(int j = 0; j < arN.length; j++){
            int c = 0;
            for(int i = 0; i < ar.length; i++){
                if(ar[i] == n){
                    c++;
                }
                arN[j] = c;
            }
            System.out.println("Количество цифр " + n + " равно: " + arN[j]);
            n--;
        }
    }
}
