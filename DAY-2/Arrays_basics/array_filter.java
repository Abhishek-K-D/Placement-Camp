import java.util.*;

/**
 * array_filter
 */
public class array_filter {

    public static void main(String[] args) {
        int[] a = { 1, 2, 3, 4, 5, 6 };

        // int[] even = Arrays.stream(a).filter(x -> x % 2 == 0).toArray();

        long Evencount = Arrays.stream(a).filter(x -> x % 2 == 0).count();
        long Oddcount = Arrays.stream(a).filter(x -> x % 2 != 0).count();

        System.out.println(Evencount);
        System.out.println(Oddcount);
    }
}