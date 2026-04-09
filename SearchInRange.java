public class SearchInRange {
    public static void main(String[] args) {
        int[] arr = {18, 12, -1, 3, 24, 56};
        int target = 14;
        int ans = linear(arr, target, 1, 4);
        System.out.println(ans);
    }
    static int linear(int[] arr, int target, int start, int end){
        if(arr.length==0){
            return -1;
        }
        for(int i = start; i<= end;i++){
            int element = arr[i];
            if(element == target){
                return i;
            }
        }
        return -1;
    }
}
