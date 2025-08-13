/*
This code demostrate how to reverse an array
 */

import java.util.Scanner;
public class ReverseAnArray {
    public static void reverse(int num[]){
        int first = 0;
        int end = num.length-1;

        while(first < end){
            int temp = num[end];
            num[end] = num[first];
            num[first] = temp;

            first++;
            end--;
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Entre size of array : ");
        int n = sc.nextInt();

        int[] number = new int[n];
        System.out.println("Entre elements of array :");
        for (int i = 0; i < number.length; i++) {
            number[i] = sc.nextInt();
        }

        reverse(number);
        for (int i = 0; i < number.length; i++) {
            System.out.print(number[i] + " ");
        }

        sc.close();
    }
}
