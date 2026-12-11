import java.util.*;

/**
 * Linked_LIst
 */
public class Linked_LIst {

    public static void main(String[]hStrings){
        LinkedList<Integer> a = new LinkedList<>();
        a.add(10);
        a.add(20);
        System.out.println(a.add(30));
        System.out.println(a);

        a.add(1,30);
        System.out.println(a);

        System.out.println(a.get(0));

        a.set(2, 40);
        System.out.println(a);

        System.out.println(a.lastIndexOf(30));
        
        System.out.println(a.size());

        System.out.println(a.isEmpty());

        a.addFirst(50);
        System.out.println(a);
        
        a.addLast(50);
        System.out.println(a);

        a.removeFirstOccurrence(30);
        System.out.println(a);

        a.removeLastOccurrence(50);
        System.out.println(a);


        LinkedList<Integer> b = new LinkedList<>();
        b.add(10);
        b.add(20);
        a.addAll(b);

        a.replaceAll(x -> x * 2);
        System.out.println(a);

        a.replaceAll(x -> x );

        a.replaceAll(x -> (x % 2 != 0) ? 1 : 0);
        System.out.println(a);

        // System.out.println(a.hashCode());
    }
}