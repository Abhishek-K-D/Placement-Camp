import java.util.*;

/**
 * stack
 */
public class stack {

    public static void main(String[]args){
        leaningstack<Integer> a = new leaningstack<>();

        a.push(10);
        a.push(20);
        a.push(30);
        a.add(40);
        System.out.println(a);

        System.out.println(a.pop());

        System.out.println(a.peek());

        System.out.println(a.empty());
        System.out.println(a.isEmpty());

        System.out.println(a.search(20));

        System.out.println(a.size());


        System.out.println(a.contains(10));

        a.clear();
        System.out.println(a);
    }
}