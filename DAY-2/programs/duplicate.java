import java.util.Arrays;

/**
 * duplicate
 */
public class duplicate {

    public static void main(String[]args){
        int[] arr = {1,1,2,2,3,4};
        int j = 0 ;
        for(int i = 0 ; i < arr.length ; i++ ){
            if(j == 0 || arr[i] != arr[j - 1]){
                arr[j] = arr[i];
                j++;
            }
        }
        System.out.println(Arrays.toString(Arrays.copyOf(arr, j)));
    }
}