/*
This code demostrate the binary sarch of an target element in an array.
 */

import java.util.Scanner;
public class BinarySearch {
    public static int binarySear(int num[], int key){
        int start = 0;
        int end = num.length-1;

        for (int i = 0; i < num.length; i++) {
            int mid = (start+end)/2;

            if(num[mid] == key){
                return mid;
            }

            if(num[mid] < key){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return -1;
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

        System.out.print("Entre target element : ");
        int targetKey = sc.nextInt();

        System.out.println("Key found at index : " + binarySear(number, targetKey));

        sc.close();
    }
}
