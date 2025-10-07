package edu.neu.mgen.lab1;

import java.util.Arrays;

public class array {
    public static void main(String[] args) {
        
        int[] x = {10, 25, 40, 55, 70};
        int[] y = {12, 22, 45, 50, 71};

        int[] z = new int[5];

        for (int i = 0; i < 5; i++) {
            z[i] = Math.max(x[i], y[i]);
        }

        String xStr = Arrays.toString(x).replace('[', '{').replace(']', '}');
        String yStr = Arrays.toString(y).replace('[', '{').replace(']', '}');
        String zStr = Arrays.toString(z).replace('[', '{').replace(']', '}');

        System.out.println("Array x = " + xStr);
        System.out.println("Array y = " + yStr);
        System.out.println("Array z = x + y = " + zStr);
    }
}