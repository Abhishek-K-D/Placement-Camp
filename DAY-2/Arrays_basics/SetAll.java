import java.util.*;

/**
 * SetAll - void setall{a[i] = (i + 1) * 1}
 */
public class SetAll {

    public static void main(String[]args){
        int[] a = new int[5];
        // Arrays.setAll(a, i -> (i + 1) * 1);
        Arrays.setAll(a, i -> (i + 1) % 2);
        System.out.println(Arrays.toString(a));
    }
}