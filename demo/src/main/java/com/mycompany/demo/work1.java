package com.mycompany.demo;

import java.util.Arrays;
import java.util.Scanner;

public class work1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

        int[] num = new int[3];
        for (int i = 0; i < 3; i++) {
            num[i] = sc.nextInt();
        }
        if (num[0] <= 100 && num[1] <= 100 && num[2] <= 100){
        Arrays.sort(num);
        String order = sc.next();

        for (int i = 0; i < 3; i++) {
            char ch = order.charAt(i);
            if (ch == 'A') {
                System.out.print(num[0]);
            } else if (ch == 'B') {
                System.out.print(num[1]);
            } else if (ch == 'C') {
                System.out.print(num[2]);
            }

            if (i < 2) {
                System.out.print(" ");
            }
        }
        } else{
            System.out.println("Error");
        }
        System.out.println();
        sc.close();
    }
}