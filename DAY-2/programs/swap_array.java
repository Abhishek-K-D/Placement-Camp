import java.util.*;

public class swap_array {

    public static void main(String[]args){
        // Scanner sc = new Scanner(System.in);
        // int[] arr = new int[5];
        // for(int i = 0 ; i < arr.length ; i++){
        //     arr[i] = sc.nextInt();
        // }
        // int left = 0 , right = arr.length - 1;
        // while(left < right){
        //     int temp = arr[left];
        //     arr[left++] = arr[right];
        //     arr[right--] = temp;
        // }
        // System.out.println(Arrays.toString(arr));
        // sc.close();


        //using char and string
        char[] s = "hello".toCharArray();
        int left = 0 , right = s.length -1;
        while(left<right){
            char temp = s[left];
            s[left++] = s[right];
            s[right--] = temp;
        }
        System.out.println(new String(s));
    }
}