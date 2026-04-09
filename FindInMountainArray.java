public class FindInMountainArray {
    public static void main(String[] args) {
        
    }
    int search(int[] arr, int target){
        int peak = peakIndexInMountainArray(arr);
        int firstTry = orderAgnosticBinarySearch(arr, target, 0, peak);
        if (firstTry != -1){
            return firstTry;
        }
        //try tosearch in 2nd half
        return orderAgnosticBinarySearch(arr, target, peak+1, arr.length-1);
    }
    static int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length-1;
        while(start < end){
            int mid = start + (end-start)/2;
            if(arr[mid] > arr[mid+1]){
                //you are in decreasing part of array
                //this may be the answer but look at left
                //this is why end != mid-1
                end = mid;
            }
            else{
                //you are in increasing part of array
                start = mid+1; //because we know that mid+1 element is greater than mid element
            }
        }
        //in the end, start == end and pointing to the largest number because of the 2 checks above
        return start; //or return end as both are equal
    }
    static int orderAgnosticBinarySearch(int[] arr,int target, int start, int end){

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
