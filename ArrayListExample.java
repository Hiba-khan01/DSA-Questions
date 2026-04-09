import java.util.*;
public class ArrayListExample {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //Syntax
        ArrayList<Integer> list = new ArrayList<>(5);

        list.add(67);
        list.add(167);
        list.add(6237);
        list.add(645677);
        list.add(6227);
        list.add(69677);
        
        list.set(0, 99);
        System.out.println(list);

        //input
        for(int i=0; i<5;i++){
            list.add(in.nextInt());
        }
        //get item at any index
        for(int i=0; i<5;i++){
            System.out.println(list.get(i));
        }
        System.out.println(list);
    }
}

