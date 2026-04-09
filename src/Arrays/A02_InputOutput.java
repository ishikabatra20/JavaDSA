package Arrays;

import java.util.Scanner;

public class A02_InputOutput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size=sc.nextInt();
        int arr[] = new int[size];
        for(int i=0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i] + " ");
        }



    }
}
