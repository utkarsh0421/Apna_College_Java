/*
This code demostrate how to find the pairs of array of numbers
**a number pair to itself shouldn't count and it is mandetory. like (2,2) these are invalid

vlid pairs : (1,2) , (2,3)
 */

import java.util.Scanner;
public class PairInAnArray {
    public static void printPair(int num[]){
        int totalPair = 0;

        for (int i = 0; i < num.length; i++) {
            int current = num[i];

            for (int j = i+1; j < num.length; j++) {
                System.out.print("(" + current + "," + num[j] + ")");
                totalPair++;
            }
            System.out.println();
        }
        System.out.println("Total number of pairs : " + totalPair);
    }

    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);

        System.out.print("Entre size of array : ");
        int n= sc.nextInt();

        int[] number = new int[n];
        System.out.println("Entre elements of array :");
        for (int i = 0; i < number.length; i++) {
            number[i] = sc.nextInt();
        }

        printPair(number);

        sc.close();
    }
}
