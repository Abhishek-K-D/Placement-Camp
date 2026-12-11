import java.util.*;

/**
 * fill - updating the existing array
 */
public class fill {
    public static void main(String[] args) {

        // int[] a = new int[4];
        // Arrays.fill(a, 7); // all the sizes of the arrays will be filled with 7

        int[] a = {1,2,3,4,5};
        Arrays.fill(a, 1, 4, 0);
        System.out.println(Arrays.toString(a));
    }
}