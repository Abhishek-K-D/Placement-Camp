import java.util.*;
/**
 * ArrayList
 */
class Array_List {

    public static void main(String[]args){
        ArrayList<Integer> a = new ArrayList<>();
        a.add(1);
        a.add(2);

        System.out.println(a.add(3));
        System.out.println(a);
        
        a.add(3,4);
        System.out.println(a.get(2));
        System.out.println(a);
        
        // System.out.println(a.set(0, 2));
        // System.out.println(a);

        // a.retainAll(Arrays.asList(2,3));
        // System.out.println(a);

        System.out.println(a.isEmpty());

        System.out.println(a.size());

        


    }
}