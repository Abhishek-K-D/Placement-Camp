import java.util.ArrayList;
import java.util.Arrays;

public class first_occurence {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.addAll(Arrays.asList(1,2,2,2,3,5));
        System.out.println(a.indexOf(2));
    }
}
