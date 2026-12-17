/**
 * multiplication - 1 to x 
 */
// public class multiplication {

//     static int start = 1;

//     static void multi(int n, int x) {

//         if (start > x) {
//             return;
//         }
//         System.out.println(n + " * " + start + " = " + (n * start));
//         start++;
//         multi(n, x);
//     }
//     public static void main(String[] args) {
//         multi(5, 10);
//     }
// }

//x to 1
public class multiplication {

    static int start = 1;

    static void multi(int n, int x) {

        if (x < 1) {
            return;
        }
        System.out.println(n + " * " + x + " = " + (n * x));
        multi(n, x - 1);
    }
    public static void main(String[] args) {
        multi(5, 10);
    }
}
