/**
 * recursion
 */
public class recursion {
    static int count = 0 ;
    // static void printnum(int n){
        // if(n>0){
        //     count++;
        //     System.out.println(n);
        //     printnum(n - 1);
        // }
    //     System.out.println(count);
    //     count++;
    //     if(count <= n){
    //         printnum(n);
    //     }
    // }
    // static int printnum(int n){
    //     System.out.println(count);
    //     count++;
    //     if(count <= n){
    //         printnum(n);
    //     }
    //     return -1;
    // }
    static int sum = 0;
    static int sum(int n){
        sum += count;
        count++;
        if(count > n){
            return sum;
        }
        return sum(n);
    }
    public static void main(String[] args) {
        // printnum(10);
        System.out.println(sum(5));
    }
}