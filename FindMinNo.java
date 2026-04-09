public class FindMinNo {
    public static void main(String[] args) {
        int[] arr = {18, 12, -1, 3, 24, 56, -7, -18};
        System.out.println(min(arr));
    }
    static int min(int[] arr){
        int ans = arr[0];
        for(int i=0;i<arr.length;i++){
            if(ans > arr[i]){
                ans = arr[i];
            }
        }
        return ans;
    }
}
