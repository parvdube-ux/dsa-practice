public class FindFAndLPosn {
    static int BinarySearch(int arr[], int target){
        int n = arr.length;
        int low = 0;
        int high = n-1;
        int start = -1;
        int end = -1;
        while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]==target){
                start = mid;
                high= mid-1;
            }
            else-if(arr[mid]<target){
                low = mid+1;
            }
            else{
                high=mid-1;
            }
        }
        while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]==target){
                end = mid;
                low = mid+1;
            }
            else-if(arr[mid]<target){
                low = mid+1;
            }
            else{
                high=mid-1;
            }
        }

    }
    public static void main(String[] args) {

    }
}
