public class PeakIndex {
    public static void main(String[] args) {
        int[] arr = {0,2,5, 7, 3,1,0};
        System.out.println(peakIndexInMountainArray(arr));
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
}
