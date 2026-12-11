import java.util.*;

/**
 * copy
 */
public class copy {

    public static void main(String[]args){
        int[] a = {1,2,3,4,5};
        int[] b = {0,0,0,0,0};
        // int[] b = Arrays.copyOf(a, 5);

        // int[] b = Arrays.copyOfRange(a, 1, 4);

        System.arraycopy(a, 0, b, 0, 5);
        
        System.out.println(Arrays.toString(b));
    }
}