package BinarySearch;

public class BS02_LC278_FirstBadVersion {
    public static void main(String[] args) {

    }
    public int firstBadVersion(int n){
        int low=0;
        int high=n;
        int ans=0;
        while(low<=high){
          //  int mid=(low+high)/2;  TLE ISSUE
            int mid=low+(high-low)/2;
            if(isBadVersion(mid)){
                ans=mid;
                high=mid-1;

            }else{//mid is good
                low=mid+1;
            }

        }
        return ans;

    }

    boolean isBadVersion(int version){
        return false;
    }
}
