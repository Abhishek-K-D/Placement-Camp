import java.util.*;

/**
 * vector
 */
public class vector {

    public static void main(String[]args){
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(20);
        a.add(30);

        a.add(3,40);
        System.out.println(a);

        System.out.println(a.set(0, 50));

        System.out.println(a.remove(0));

        System.out.println(a.contains(20));

        System.out.println(a.indexOf(20));

        System.out.println(a.lastIndexOf(40));

        System.out.println(a.size());

        System.out.println(a.isEmpty());

        System.out.println(a);
        
        // a.clear();
        // System.out.println(a);
        
        System.out.println(a.isEmpty());
        System.out.println(a);

        Vector<Integer> b = new Vector<>();

        b.add(50);
        b.add(60);
        b.add(70);

        System.out.println(a.addAll(b));
        System.out.println(a);


        System.out.println(a.capacity()); //default value is 10 
    }
}