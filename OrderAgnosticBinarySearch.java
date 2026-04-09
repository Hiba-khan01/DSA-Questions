public class OrderAgnosticBinarySearch {
    public static void main(String[] args) {
        int[] arr = {-2,-4,2,3,5,7,12,15,18,34,45};
        int target = 18;
        int ans = orderAgnosticBinarySearch(arr, target);
        System.out.println(ans);
        
    }
    static int orderAgnosticBinarySearch(int[] arr,int target){
        int start =0;
        int end = arr.length-1;

        //find whether array is sorted in ascending or descending
        // boolean isAsc;
        // if(arr[start]< arr[end]){
        //     isAsc = true;
        // }
        // else{
        //     isAsc = false;
        // }
        boolean isAsc = arr[start] < arr[end];

        while(start <=end){
        //  int mid = (start+end)/2;
        //better way to find mid
            int mid= start + (end-start)/2;
            if(arr[mid] == target){
                return mid;
            }
            if(isAsc){
                if(target < arr[mid]){
                end = mid-1;
                }
                else{
                start = mid+1;
                }
            }
            else{
                if(target > arr[mid]){
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
    }
    return -1;
    }
}
