package Arrays;

public class A05_ArraySwap3 {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        int brr[] = {7,8,9,10,11,12};
        System.out.println(arr[1] + " " + brr[1]);
        swap(arr,brr);
        System.out.println("Main fxn");
        System.out.println(arr[1] + " " + brr[1]);
    }

    public static void swap(int[] arr, int[] brr) {
        int temp[] = arr;
        arr = brr;
        brr = temp;
        System.out.println("Swap fxn");
        System.out.println(arr[1] + " " + brr[1]);
    }
}
