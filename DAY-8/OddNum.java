/**
 * OddNum - 1 to n
 */
// public class OddNum {
//     static int start = 1;
//     static void odd(int n){
//     if(start <= n){
//         odd(n - 1);
//         if(n % 2 != 0){
//             System.out.println(n);
//         }
//     }
// }
//     public static void main(String[] args) {
//         odd(10);
//     }
// }

// n to 1
public class OddNum {
    static int start = 1;
    static void odd(int n){
    if(start <= n){
        if(n % 2 != 0){
            System.out.println(n);
        }
        odd(n - 1);
    }
}
    public static void main(String[] args) {
        odd(10);
    }
}