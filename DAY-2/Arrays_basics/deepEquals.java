import java.util.*;

/**
 * deepEquals
 */
public class deepEquals {

    public static void main(String[]args){
        int[][] a = {{1,2}, {3,4}};
        int[][] b = {{1,2}, {3,4}};
        System.out.println(Arrays.deepEquals(a, b));
    }
}