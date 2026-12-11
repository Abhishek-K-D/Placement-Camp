import java.util.Arrays;

/**
 * move_zeros_end
 */
public class move_zeros_end {

    public static void main(String[]args){
        int[] arr = {1,0,2,0,3,0,0};
        int j = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] != 0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j++] = temp;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}