/*
 This code finds the largest and smallest element in aarray
 */

 import java.util.*;
public class LargestNumber {
    public static int largestNum(int num[]){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        for (int i = 0; i < num.length; i++) {
            if(largest < num[i]){
                largest = num[i];
            }
            if(smallest > num[i]){
                smallest = num[i];
            }
        }
        System.out.println("Smallest elements is : " + smallest);

        return largest;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Entre size of array : ");
        int n = sc.nextInt();

        System.out.println("Entre elements of array :");
        int[] number = new int[n];
        for (int i = 0; i < number.length; i++) {
            number[i] = sc.nextInt();
        }

        System.out.println("Largest element is : " + largestNum(number));

        sc.close();
    }
}
