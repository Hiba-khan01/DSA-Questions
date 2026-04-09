public class InfiniteArray {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10,12,14,16,18,20,22,24,26,28,30};
        int target = 18;
        System.out.println(findingRange(arr, target));
    }
    static int findingRange(int[] arr, int target){
        //first find the range
        //first start with a box of size 2
        int start = 0;
        int end = 1;
        while(target > arr[end]){
            int newstart = end+1;
            end = end+ (end-start +1)*2;
            start = newstart;
        }
        return binarySearch(arr, target, start, end);
    }
    static int binarySearch(int[] arr, int target, int start, int end){
        while(start <=end){
        //  int mid = (start+end)/2;
        //better way to find mid
            int mid= start + (end-start)/2;
            if(arr[mid] == target){
                return mid;
            }
            if(target < arr[mid]){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return -1;
    }
}

