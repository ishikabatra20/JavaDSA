package Arrays;

public class A03_ArraySwap {
    public static void main(String[] args) {

        int arr[] = {10,20,30,40,50};
        System.out.println(arr[1] + " " + arr[3]);
        swap(arr[1],arr[3]);
        System.out.println(arr[1] + " " + arr[3]);
    }
    public static void swap(int a, int b) {
        int temp = a;
        a= b;
        b= temp;

    }
}
