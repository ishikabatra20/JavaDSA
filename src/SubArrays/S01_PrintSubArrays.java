package SubArrays;

import java.util.Scanner;

public class S01_PrintSubArrays {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int size = sc.nextInt();
        int arr[] = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {        //starting point
            for (int j = i; j <arr.length ; j++) {    //ending point
                for (int k = i; k <=j ; k++) {        //print all subarrays b/w i&j
                    System.out.print(arr[k]+" ");

                }
                System.out.println();
            }

        }
    }
}
