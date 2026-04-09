package SubArrays;

public class S03_Approach2OfS02 {
    public static void main(String[] args) {
        int arr[] ={1,2,3,4,5};
        int max =approach2(arr);
        System.out.println(max);

    }
    public static int approach2(int arr[]) {

        int max=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int sum=arr[i];
            max=Math.max(sum,max);
            for (int j = i+1; j <arr.length ; j++) {
                sum+=arr[j];
                max=Math.max(sum,max);
            }
        }
        return max;
    }
}
