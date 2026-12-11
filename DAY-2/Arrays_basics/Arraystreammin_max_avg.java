import java.util.*;

/**
 * Arraystreammin
 */
public class Arraystreammin_max_avg {

    public static void main(String[] args){
        int[] a = {1,2,3,4};
        int min = Arrays.stream(a).min().orElse(0);
        System.out.println(min);

        int max = Arrays.stream(a).max().orElse(0);
        System.out.println(max);

        double avg = Arrays.stream(a).average().orElse(0);
        System.out.println(avg);
    }
}