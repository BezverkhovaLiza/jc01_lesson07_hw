package edu.jc1.less07.start;

import java.util.Arrays;

public class Task03 {
    public static void main(String[] args) {
        int[] arN = new int[5];
        int[] arM = new int[4];
        int[] arNM = new int[arM.length + arN.length];

        arN[0] = 1; arN[1] = -8; arN[2] = 4; arN[3] = -5; arN[4] = 6;
        arM[0] = 5; arM[1] = 2; arM[2] = -1; arM[3] = 9;

        Arrays.sort(arN);
        Arrays.sort(arM);

        int a = 0;
        int b = 0;

        for(a = 0; a < arN.length; a++){
            arNM[a] = arN[a];
        }

        for(b = 0; b < arM.length; b++){
            arNM[a + b] = arM[b];
        }

        Arrays.sort(arNM);

        for(int i = 0; i < arNM.length; i++){
            System.out.print(arNM[i] + " ");
        }
    }
}
