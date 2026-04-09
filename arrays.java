
public class arrays {
    public static void main(String[] args) {
        //syntax
    //dataype[] variable_name = new datatype[size];
       int[] rollno = new int [5]; 
       int[] rollno2 = {2,4,5,6,7};

       int[] ros; //declaration of array. ros is getting defined in the stack.
       ros = new int[5]; //actually here object is being created in the heap memory
    // new keyword is used to create an object in heap memory
    System.out.println(ros[0]);

    String[] arr = new String[4];
    System.out.println(arr[0]);
    }
}
