public class Floor {
    public static void main(String[] args) {
       
        int[] arr = {-2,-4,2,3,5,7,12,15,18,34,45};
        int target = 23;
        int ans = floor(arr, target);
        System.out.println(ans);
    } 
    static int floor(int[] arr, int target){ 
        int start = 0;
        int end = arr.length-1;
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
        return end;
    }
}
