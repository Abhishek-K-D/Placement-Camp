import java.util.Scanner;

public class name {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char[] arr=s.toCharArray();
        for(int i = 0 ; i < arr.length ; i++){
            for(int j = 0 ; j < arr.length ; j++){
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
