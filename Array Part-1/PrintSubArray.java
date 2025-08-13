/*
This code demostrate hoe to print all the sub array of a array of number.
 */

import java.util.Scanner;
public class PrintSubArray {
    public static void printSubArr(int num[]){
        for (int i = 0; i < num.length; i++) {
            for (int j = i; j < num.length; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(num[k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Entre size of array : ");
        int n = sc.nextInt();

        System.out.println("Entre elemenst of array :");
        int[] number = new int[n];
        for (int i = 0; i < number.length; i++) {
            number[i] = sc.nextInt();
        }
        printSubArr(number);

        
        sc.close();
    }
}