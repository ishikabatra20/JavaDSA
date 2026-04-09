package BinarySearch;

public class BS01_BinarySearch {
    public static void main(String[] args) {
        int arr[]={-1,3, 6,11,102,111,124,200};
        int target=200;
        int res = binarySearch(arr, target);
        System.out.println(res);

    }

    private static int binarySearch(int[] arr, int target) {
        int lo=0;
        int hi=arr.length-1;

        for (int i = 0; i <arr.length ; i++) {
            int mid = (lo+hi)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]<target){
                lo=mid+1;
            }else{ //arr[mid]>target
                hi=mid-1;
            }

        }


        return -1;

    }
}
