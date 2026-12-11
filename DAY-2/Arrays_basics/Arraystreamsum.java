import java.util.*;

/**
 * Arraystreamsum
 */
class Arraystreamsum {

    public static void main(String[]args){
        int[] a = {1,2,3,4};
        int sum = Arrays.stream(a).sum();
        System.out.println(sum);
    }
}