package edu.jc1.less07.start;

public class Task02 {
    public static void main(String[] args) {
        String[] ar1 = {"a", "b", "c", "b", "a"};
        String[] ar2 = new String[ar1.length];

        for(int i = 0; i < ar1.length; i++){
            ar2[i] = ar1[ar1.length - (i + 1)];
        }

        String a1 = "";

        for(int i = 0; i < ar1.length; i++){
            a1 = a1 + ar1[i];
        }

        System.out.println(a1);

        String a2 = "";

        for(int i = 0; i < ar1.length; i++){
            a2 = a2 + ar2[i];
        }

        System.out.println(a2);

        if(a1.equals(a2)){
            System.out.println("Массив является полидромом.");
        }
        else{
            System.out.println("Массив не является полидромом.");
        }
    }
}
