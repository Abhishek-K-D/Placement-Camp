/**
 * factorial
 */
public class factorial {
    static int Fact(int n){
        if(n==1){
            return n;
        }
        return n * Fact(n-1);
    }
    public static void main(String[] args) {
        System.out.println(Fact(5));
    }
}