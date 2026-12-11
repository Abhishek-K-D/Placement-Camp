import java.util.*;

/**
 * Reference_copy - When array 'a' is initialised to array 'b' . when changes
 * made in array 'a' both the elements of 'a' and 'b' changes.
 */
public class Reference_copy {

    public static void main(String[] args) {
        int[] a = { 10, 20, 30 };
        int[] b = a;
        a[0] = 100;
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
    }
}