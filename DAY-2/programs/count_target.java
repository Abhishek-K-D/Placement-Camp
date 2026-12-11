import java.util.Arrays;

/**
 * count_target
 */
public class count_target {

    public static void main(String[]args){
        int[] arr = {8, 3, 5, 3, 9, 3};
        int target = 3;
        long count = Arrays.stream(arr).filter(x -> x == target).count();
        System.out.println(count);
    }
}