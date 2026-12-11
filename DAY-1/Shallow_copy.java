import java.util.*;

/**
 * Shallow_copy - 
 */
public class Shallow_copy {
    public static void main(String[]args){
        int[][] a = {{10,20} , {30,40}};
        int[][] b = a.clone();
        a[0][0] = 100; 

        System.out.println(Arrays.deepToString(a));
        System.out.println(Arrays.deepToString(b));
    }
}