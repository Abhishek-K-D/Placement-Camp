public class reverse {
    static void rev(int[] a , int i ){
        if (i < 0) return ;
        System.out.print(a[i] + " ");
        rev(a, i - 1);
    }
    
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        rev(a, a.length - 1);
    }
}
