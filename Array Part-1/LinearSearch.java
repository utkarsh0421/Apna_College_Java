/*
This code demostrate the linear search for a target element.
 */

import java.util.Scanner;
public class LinearSearch {
    public static int linearSearch(int num[], int key){
        for(int i=0; i<num.length; i++){
            if(num[i] == key){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Entre size of array : ");
        int n=sc.nextInt();

        int[] number = new int[n];
        System.out.println("Entre elements of array : ");
        for (int i = 0; i < number.length; i++) {
            number[i]=sc.nextInt();
        }

        System.out.print("Entre target emelent : ");
        int targetKey=sc.nextInt();

        System.out.println("The target element found at index : " + linearSearch(number, targetKey));
        
        sc.close();
    }
}