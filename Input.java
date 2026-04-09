import java.util.Arrays;
import java.util.Scanner;
public class Input {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = new int[5];

        //ARRAY OF PRIMITIVES
        // arr[0] = 23;
        // arr[1] = 34;
        // arr[2] = 56;
        // arr[3] = 35;
        // arr[4] = 98;
        
        // System.out.println(arr[3]);
        //Input using for loop
        System.out.println("Enter the array:");
        for(int i=0; i<arr.length; i++){
            arr[i] = in.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        // System.out.println("The array is:");
        // for(int i=0; i<arr.length; i++){
        //     System.out.print(arr[i]+" ");
        // }
        // System.out.println();
        // for(int num : arr){ //for every element in array, it prints the element
        //     System.out.print(num+" "); // here num represents element of array
        // }
    }
}