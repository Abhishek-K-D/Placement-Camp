import java.util.*;

/**
 * binary_search
 */
public class binary_search {

    public static void main(String[]args){
        int[] a = {1,2,3,4,5};
        int index = Arrays.binarySearch(a, 3);
        System.out.println(index);
    }
}