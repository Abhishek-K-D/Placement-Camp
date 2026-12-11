import java.util.*;

/**
 * arrays_sort
 */
public class arrays_sort {

    public static void main(String[]args){
        int[] a = {4,3,2,1};
        // Arrays.sort(a);
        Arrays.sort(a, 1, 4); 
        
        System.out.println(Arrays.toString(a));
    }
}