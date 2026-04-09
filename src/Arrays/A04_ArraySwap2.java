package Arrays;

public class A04_ArraySwap2 {
    public static void main(String[] args) {

        int arr[] = {10,20,30,40,50};
        System.out.println(arr[1] + " " + arr[3]);
        swap(1,3,arr);
        System.out.println(arr[1] + " " + arr[3]);
    }
    public static void swap(int a, int b,int arr[]) {

        int temp = arr[a];
        arr[a]= arr[b];
        arr[b]= temp;
    }
}
